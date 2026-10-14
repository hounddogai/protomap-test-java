package com.acme.finance.credit.collateral.segment;

import java.util.ArrayList;
import java.util.List;

public final class BatchedCollateralSegmentRules {
    private BatchedCollateralSegmentRules() {}

    public static BatchedCollateralSegmentValidator defaultBatchedCollateralSegmentValidator() {
        return new BatchedCollateralSegmentValidator(
                new ArrayList<>(List.of(
                        new BatchedCollateralSegmentBatchSizeRangeRule(16, 32),
                        new BatchedCollateralSegmentLedgerCodeLengthRule(64),
                        new BatchedCollateralSegmentExpiresAtRangeRule(64, 255),
                        new BatchedCollateralSegmentNameLengthRule(64),
                        new BatchedCollateralSegmentRetriesRangeRule(16, 255))));
    }
}
