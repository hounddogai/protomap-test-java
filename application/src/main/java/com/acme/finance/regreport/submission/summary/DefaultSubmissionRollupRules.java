package com.acme.finance.regreport.submission.summary;

import java.util.ArrayList;
import java.util.List;

public final class DefaultSubmissionRollupRules {
    private DefaultSubmissionRollupRules() {}

    public static DefaultSubmissionRollupValidator defaultDefaultSubmissionRollupValidator() {
        return new DefaultSubmissionRollupValidator(
                new ArrayList<>(List.of(
                        new DefaultSubmissionRollupCodeLengthRule(64),
                        new DefaultSubmissionRollupStartsAtRangeRule(64, 255),
                        new DefaultSubmissionRollupMarginRangeRule(2.5, 372.6),
                        new DefaultSubmissionRollupInterestRateRangeRule(7.5, 3852.3),
                        new DefaultSubmissionRollupLabelLengthRule(86400),
                        new DefaultSubmissionRollupCounterpartyLengthRule(3600))));
    }
}
