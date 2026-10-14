package com.acme.finance.regreport.template.assignment;

/** How screens and exports show a template assignment. */
public record TemplateAssignmentView(
        String code,
        String name,
        String floorValueText,
        String weightText,
        String attempts,
        String graceDaysText,
        String locale,
        String margin,
        String statusLabel) {}
