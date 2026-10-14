package com.acme.finance.regreport.filing.profile;

/** How screens and exports show a rolling filing window. */
public record RollingFilingWindowView(
        String codeText,
        String nameText,
        String source,
        String windowDays,
        String sequenceText,
        String costCenter,
        String endsAt,
        String priorityText,
        String statusLabel) {}
