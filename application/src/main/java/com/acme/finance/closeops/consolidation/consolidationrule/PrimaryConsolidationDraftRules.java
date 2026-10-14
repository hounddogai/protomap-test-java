package com.acme.finance.closeops.consolidation.consolidationrule;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryConsolidationDraftRules {
    private PrimaryConsolidationDraftRules() {}

    public static PrimaryConsolidationDraftValidator defaultPrimaryConsolidationDraftValidator() {
        return new PrimaryConsolidationDraftValidator(
                new ArrayList<>(List.of(
                        new PrimaryConsolidationDraftRequiredReviewerRule("primary consolidation draft needs this field"),
                        new PrimaryConsolidationDraftTenorDaysRangeRule(120, 86400),
                        new PrimaryConsolidationDraftLabelLengthRule(3600),
                        new PrimaryConsolidationDraftCodeLengthRule(3600),
                        new PrimaryConsolidationDraftRequiredFiscalPeriodRule("primary consolidation draft needs an entry"),
                        new PrimaryConsolidationDraftAllowedCodeRule(new ArrayList<>(List.of("tiered", "pending", "default"))))));
    }
}
