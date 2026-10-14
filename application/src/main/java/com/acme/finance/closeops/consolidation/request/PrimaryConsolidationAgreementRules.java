package com.acme.finance.closeops.consolidation.request;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryConsolidationAgreementRules {
    private PrimaryConsolidationAgreementRules() {}

    public static PrimaryConsolidationAgreementValidator defaultPrimaryConsolidationAgreementValidator() {
        return new PrimaryConsolidationAgreementValidator(
                new ArrayList<>(List.of(
                        new PrimaryConsolidationAgreementRequiredSourceRule("primary consolidation agreement needs an entry"),
                        new PrimaryConsolidationAgreementRequiredCodeRule("primary consolidation agreement needs this field"),
                        new PrimaryConsolidationAgreementRequiredTitleRule("primary consolidation agreement needs this field"),
                        new PrimaryConsolidationAgreementAllowedTitleRule(new ArrayList<>()))));
    }
}
