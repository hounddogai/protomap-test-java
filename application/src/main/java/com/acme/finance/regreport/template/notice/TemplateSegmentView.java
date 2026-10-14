package com.acme.finance.regreport.template.notice;

/** How screens and exports show a template segment. */
public record TemplateSegmentView(
        String codeText,
        String name,
        String revisionText,
        String reviewer,
        String capacity,
        String visible,
        String windowDays,
        String thresholdText,
        String tenorDaysText,
        String maximum,
        String statusLabel) {}
