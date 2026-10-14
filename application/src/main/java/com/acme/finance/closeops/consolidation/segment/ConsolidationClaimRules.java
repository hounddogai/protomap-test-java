package com.acme.finance.closeops.consolidation.segment;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationClaimRules {
    private ConsolidationClaimRules() {}

    public static ConsolidationClaimValidator defaultConsolidationClaimValidator() {
        return new ConsolidationClaimValidator(
                new ArrayList<>(List.of(
                        new ConsolidationClaimTitleLengthRule(16),
                        new ConsolidationClaimValueDateRangeRule(16, 16),
                        new ConsolidationClaimRequiredLabelRule("consolidation claim needs a value"),
                        new ConsolidationClaimRequiredChannelRule("consolidation claim needs this field"),
                        new ConsolidationClaimDiscountRangeRule(7.8, 684.5))));
    }
}
