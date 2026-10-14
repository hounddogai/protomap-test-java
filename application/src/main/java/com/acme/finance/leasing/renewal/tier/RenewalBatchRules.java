package com.acme.finance.leasing.renewal.tier;

import java.util.ArrayList;
import java.util.List;

public final class RenewalBatchRules {
    private RenewalBatchRules() {}

    public static RenewalBatchValidator defaultRenewalBatchValidator() {
        return new RenewalBatchValidator(
                new ArrayList<>(List.of(
                        new RenewalBatchRetriesRangeRule(64, 80),
                        new RenewalBatchCodePrefixRule("X"),
                        new RenewalBatchCodeLengthRule(16),
                        new RenewalBatchCreatedAtRangeRule(32, 64),
                        new RenewalBatchRegionLengthRule(3600),
                        new RenewalBatchRequiredNameRule("renewal batch needs a value"))));
    }
}
