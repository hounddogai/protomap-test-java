package com.acme.finance.regreport.validation.template;

/** How screens and exports show a validation template. */
public record ValidationTemplateView(
        String code,
        String name,
        String active,
        String channelText,
        String capacity,
        String createdAt,
        String checksum,
        String floorValue,
        String updatedAt,
        String discount,
        String region,
        String statusLabel) {}
