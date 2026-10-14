package com.acme.finance.credit.rating.exception;

import java.util.ArrayList;
import java.util.List;

public final class BatchedRatingBatchRules {
    private BatchedRatingBatchRules() {}

    public static BatchedRatingBatchValidator defaultBatchedRatingBatchValidator() {
        return new BatchedRatingBatchValidator(
                new ArrayList<>(List.of(
                        new BatchedRatingBatchMarginRangeRule(8.6, 4974.5),
                        new BatchedRatingBatchLedgerCodeLengthRule(3600),
                        new BatchedRatingBatchRequiredChannelRule("batched rating batch needs an entry"),
                        new BatchedRatingBatchCodePrefixRule("Q"))));
    }
}
