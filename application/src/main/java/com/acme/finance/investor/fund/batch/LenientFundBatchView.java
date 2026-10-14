package com.acme.finance.investor.fund.batch;

/** How screens and exports show a lenient fund batch. */
public record LenientFundBatchView(
        String code,
        String nameText,
        String source,
        String invoiceRef,
        String channel,
        String visibleText,
        String region,
        String score,
        String statusLabel) {}
