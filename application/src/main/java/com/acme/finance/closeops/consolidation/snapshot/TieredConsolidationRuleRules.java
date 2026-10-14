package com.acme.finance.closeops.consolidation.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class TieredConsolidationRuleRules {
    private TieredConsolidationRuleRules() {}

    public static TieredConsolidationRuleValidator defaultTieredConsolidationRuleValidator() {
        return new TieredConsolidationRuleValidator(
                new ArrayList<>(List.of(
                        new TieredConsolidationRuleRequiredReviewerRule("tiered consolidation rule needs this field"),
                        new TieredConsolidationRuleChannelLengthRule(86400),
                        new TieredConsolidationRuleRequiredChannelRule("tiered consolidation rule needs this field"),
                        new TieredConsolidationRuleCodePrefixRule("Q"))));
    }
}
