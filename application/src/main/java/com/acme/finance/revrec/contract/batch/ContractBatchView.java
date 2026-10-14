package com.acme.finance.revrec.contract.batch;

/** How screens and exports show a contract batch. */
public record ContractBatchView(
        String code,
        String title,
        String categoryText,
        String pinned,
        String country,
        String externalRefText,
        String channel,
        String unitText,
        String costText,
        String active,
        String ceiling,
        String statusLabel) {}
