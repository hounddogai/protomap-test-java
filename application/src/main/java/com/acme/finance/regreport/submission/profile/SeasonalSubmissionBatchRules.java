package com.acme.finance.regreport.submission.profile;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalSubmissionBatchRules {
    private SeasonalSubmissionBatchRules() {}

    public static SeasonalSubmissionBatchValidator defaultSeasonalSubmissionBatchValidator() {
        return new SeasonalSubmissionBatchValidator(
                new ArrayList<>(List.of(
                        new SeasonalSubmissionBatchRequiredTitleRule("seasonal submission batch needs a value"),
                        new SeasonalSubmissionBatchInterestRateRangeRule(6.6, 4911.1),
                        new SeasonalSubmissionBatchCodePrefixRule("REF"),
                        new SeasonalSubmissionBatchTitleLengthRule(1000),
                        new SeasonalSubmissionBatchGlAccountLengthRule(80))));
    }
}
