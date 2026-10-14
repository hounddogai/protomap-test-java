package com.acme.finance.regreport.validation.validationtemplate;

/** How screens and exports show a weighted validation template. */
public record WeightedValidationTemplateView(
        String codeText,
        String title,
        String pinnedText,
        String channelText,
        String startsAtText,
        String region,
        String externalRef,
        String statusLabel) {}
