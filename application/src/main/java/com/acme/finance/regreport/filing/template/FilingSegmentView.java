package com.acme.finance.regreport.filing.template;

/** How screens and exports show a filing segment. */
public record FilingSegmentView(
        String code,
        String label,
        String categoryText,
        String tenorDays,
        String threshold,
        String title,
        String unitText,
        String approvedText,
        String nameText,
        String entityCodeText,
        String locale,
        String statusLabel) {}
