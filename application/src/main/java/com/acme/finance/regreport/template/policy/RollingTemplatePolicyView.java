package com.acme.finance.regreport.template.policy;

/** How screens and exports show a rolling template policy. */
public record RollingTemplatePolicyView(
        String code,
        String labelText,
        String channelText,
        String revision,
        String minimum,
        String priority,
        String windowDaysText,
        String country,
        String statusLabel) {}
