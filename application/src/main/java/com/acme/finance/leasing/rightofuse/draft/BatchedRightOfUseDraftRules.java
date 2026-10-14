package com.acme.finance.leasing.rightofuse.draft;

import java.util.ArrayList;
import java.util.List;

public final class BatchedRightOfUseDraftRules {
    private BatchedRightOfUseDraftRules() {}

    public static BatchedRightOfUseDraftValidator defaultBatchedRightOfUseDraftValidator() {
        return new BatchedRightOfUseDraftValidator(
                new ArrayList<>(List.of(
                        new BatchedRightOfUseDraftAllowedTitleRule(new ArrayList<>(List.of("weighted", "global"))),
                        new BatchedRightOfUseDraftLocaleLengthRule(1000),
                        new BatchedRightOfUseDraftTitleLengthRule(1000))));
    }
}
