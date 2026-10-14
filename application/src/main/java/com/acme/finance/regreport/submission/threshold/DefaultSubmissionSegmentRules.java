package com.acme.finance.regreport.submission.threshold;

import java.util.ArrayList;
import java.util.List;

public final class DefaultSubmissionSegmentRules {
    private DefaultSubmissionSegmentRules() {}

    public static DefaultSubmissionSegmentValidator defaultDefaultSubmissionSegmentValidator() {
        return new DefaultSubmissionSegmentValidator(
                new ArrayList<>(List.of(
                        new DefaultSubmissionSegmentCodePrefixRule("OPS"),
                        new DefaultSubmissionSegmentRequiredTitleRule("default submission segment needs an entry"),
                        new DefaultSubmissionSegmentQuantityRangeRule(64, 3600))));
    }
}
