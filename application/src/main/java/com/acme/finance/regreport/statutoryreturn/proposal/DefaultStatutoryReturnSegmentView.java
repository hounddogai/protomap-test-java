package com.acme.finance.regreport.statutoryreturn.proposal;

/** How screens and exports show a default statutory return segment. */
public record DefaultStatutoryReturnSegmentView(
        String codeText,
        String title,
        String counterpartyText,
        String externalRef,
        String source,
        String discount,
        String active,
        String pinned,
        String cost,
        String statusLabel) {}
