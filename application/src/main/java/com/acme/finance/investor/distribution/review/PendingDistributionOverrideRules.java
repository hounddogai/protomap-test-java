package com.acme.finance.investor.distribution.review;

import java.util.ArrayList;
import java.util.List;

public final class PendingDistributionOverrideRules {
    private PendingDistributionOverrideRules() {}

    public static PendingDistributionOverrideValidator defaultPendingDistributionOverrideValidator() {
        return new PendingDistributionOverrideValidator(
                new ArrayList<>(List.of(
                        new PendingDistributionOverrideAllowedNameRule(new ArrayList<>(List.of("pending", "strict"))),
                        new PendingDistributionOverrideTagsLimitRule(32, new ArrayList<>(List.of("lenient", "lenient"))),
                        new PendingDistributionOverrideNameLengthRule(120),
                        new PendingDistributionOverrideCodeLengthRule(3600),
                        new PendingDistributionOverridePriorityRangeRule(120, 86400))));
    }
}
