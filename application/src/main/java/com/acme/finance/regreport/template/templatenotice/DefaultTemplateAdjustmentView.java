package com.acme.finance.regreport.template.templatenotice;

/** How screens and exports show a default template adjustment. */
public record DefaultTemplateAdjustmentView(
        String code,
        String nameText,
        String contactEmail,
        String costCenter,
        String countryText,
        String startsAt,
        String locale,
        String windowDays,
        String region,
        String graceDaysText,
        String statusLabel) {}
