package com.acme.finance.closeops.consolidation.agreement;

import java.util.ArrayList;
import java.util.List;

public final class GlobalConsolidationClaimRules {
    private GlobalConsolidationClaimRules() {}

    public static GlobalConsolidationClaimValidator defaultGlobalConsolidationClaimValidator() {
        return new GlobalConsolidationClaimValidator(
                new ArrayList<>(List.of(
                        new GlobalConsolidationClaimAmountRangeRule(4.3, 3902.3),
                        new GlobalConsolidationClaimCodeLengthRule(80),
                        new GlobalConsolidationClaimRequiredNameRule("global consolidation claim needs an entry"),
                        new GlobalConsolidationClaimAllowedCategoryRule(
                                new ArrayList<>(List.of("manual", "capped", "weighted"))),
                        new GlobalConsolidationClaimCodePrefixRule("REF"),
                        new GlobalConsolidationClaimSourceLengthRule(120))));
    }
}
