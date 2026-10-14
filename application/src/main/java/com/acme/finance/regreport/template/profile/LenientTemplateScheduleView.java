package com.acme.finance.regreport.template.profile;

/** How screens and exports show a lenient template schedule. */
public record LenientTemplateScheduleView(
        String code,
        String titleText,
        String archived,
        String tenorDaysText,
        String labelText,
        String statusLabel) {}
