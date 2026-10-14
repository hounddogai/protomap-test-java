package com.acme.finance.fpna.headcountplan.batch;

/** How screens and exports show a adaptive headcount plan batch. */
public record AdaptiveHeadcountPlanBatchView(
        String code,
        String labelText,
        String source,
        String revision,
        String pinned,
        String valueDateText,
        String sequence,
        String statusLabel) {}
