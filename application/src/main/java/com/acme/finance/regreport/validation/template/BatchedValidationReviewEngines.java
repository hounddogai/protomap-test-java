package com.acme.finance.regreport.validation.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedValidationReviewEngines {
    private BatchedValidationReviewEngines() {}

    public static BatchedValidationReviewEngine defaultBatchedValidationReviewEngine(Registry flags) {
        return new BatchedValidationReviewEngine(
                new ArrayList<>(List.of(
                        new CapBatchedValidationReviewAdjuster(13556.0),
                        new FlaggedBatchedValidationReviewAdjuster(flags, "batched-validation-review-adaptive", 2.3),
                        new SegmentBatchedValidationReviewAdjuster(
                                new HashMap<>(Map.of("north", 1.18, "online", 1.09, "east", 0.92))),
                        new MinimumBatchedValidationReviewAdjuster(22.6))),
                new ArrayList<>(),
                0.6,
                99635.2);
    }
}
