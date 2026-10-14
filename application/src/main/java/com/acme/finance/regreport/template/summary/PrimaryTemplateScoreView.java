package com.acme.finance.regreport.template.summary;

/** How screens and exports show a primary template score. */
public record PrimaryTemplateScoreView(
        String codeText,
        String title,
        String label,
        String expiresAt,
        String visible,
        String statusLabel) {}
