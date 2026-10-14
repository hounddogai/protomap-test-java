package com.acme.finance.closeops.consolidation.consolidationrule;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationDraftRules {
    private ConsolidationDraftRules() {}

    public static ConsolidationDraftValidator defaultConsolidationDraftValidator() {
        return new ConsolidationDraftValidator(
                new ArrayList<>(List.of(
                        new ConsolidationDraftRateRangeRule(6.2, 3511.3),
                        new ConsolidationDraftCodePrefixRule("ACM"),
                        new ConsolidationDraftGlAccountLengthRule(3600),
                        new ConsolidationDraftRequiredCodeRule("consolidation draft needs an entry"),
                        new ConsolidationDraftLabelLengthRule(16))));
    }
}
