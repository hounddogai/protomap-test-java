package com.acme.finance.regreport.filing.checkpoint;

/** How screens and exports show a filing checkpoint. */
public record FilingCheckpointView(
        String code,
        String name,
        String externalRef,
        String ledgerCodeText,
        String segment,
        String discountText,
        String durationMinutes,
        String glAccountText,
        String sourceText,
        String locale,
        String thresholdText,
        String statusLabel) {}
