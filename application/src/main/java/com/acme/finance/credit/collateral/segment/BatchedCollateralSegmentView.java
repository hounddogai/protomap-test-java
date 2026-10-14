package com.acme.finance.credit.collateral.segment;

/** How screens and exports show a batched collateral segment. */
public record BatchedCollateralSegmentView(
        String codeText,
        String name,
        String expiresAt,
        String priority,
        String retries,
        String batchSize,
        String maximum,
        String floorValue,
        String revisionText,
        String ledgerCode,
        String statusLabel) {}
