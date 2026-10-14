package com.acme.finance.regreport.template.exception;

/** How screens and exports show a regional template digest. */
public record RegionalTemplateDigestView(
        String code,
        String titleText,
        String region,
        String name,
        String tenorDays,
        String principalText,
        String attemptsText,
        String category,
        String durationMinutes,
        String limitText,
        String score,
        String statusLabel) {}
