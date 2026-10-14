package com.acme.finance.regreport.validation.manifest;

/** How screens and exports show a validation summary. */
public record ValidationSummaryView(
        String codeText,
        String label,
        String costCenter,
        String endsAt,
        String visible,
        String tenorDays,
        String durationMinutes,
        String pinned,
        String statusLabel) {}
