package com.hrms.s3DemoApplication.controller;

import com.hrms.s3DemoApplication.service.S3Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
public class S3Controller {
    @Autowired
    S3Service s3Service;

    @PostMapping("/upload")
    public ResponseEntity<String> upload(@RequestParam MultipartFile file)throws IOException {
        String fileName=s3Service.uploadFile(file);
        return ResponseEntity.ok("File Uploaded Successfully "+fileName);
    }

    @GetMapping("/download/{fileName}")
    public ResponseEntity<byte[]> download(@PathVariable String fileName){
        byte[] data=s3Service.downloadFile(fileName);
        return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename=\"" + fileName + "\"")
                .body(data);
    }
}
