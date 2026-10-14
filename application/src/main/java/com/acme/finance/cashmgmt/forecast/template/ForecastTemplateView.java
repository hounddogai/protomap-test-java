package com.acme.finance.cashmgmt.forecast.template;

/** How screens and exports show a forecast template. */
public record ForecastTemplateView(
        String codeText,
        String nameText,
        String archived,
        String sequenceText,
        String principal,
        String externalRef,
        String minimumText,
        String entityCode,
        String statusLabel) {}
