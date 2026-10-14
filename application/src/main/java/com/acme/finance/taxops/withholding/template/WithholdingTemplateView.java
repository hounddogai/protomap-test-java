package com.acme.finance.taxops.withholding.template;

/** How screens and exports show a withholding template. */
public record WithholdingTemplateView(
        String codeText,
        String nameText,
        String costCenter,
        String segmentText,
        String ceilingText,
        String amount,
        String score,
        String statusLabel) {}
