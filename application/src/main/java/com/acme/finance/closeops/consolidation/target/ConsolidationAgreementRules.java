package com.acme.finance.closeops.consolidation.target;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationAgreementRules {
    private ConsolidationAgreementRules() {}

    public static ConsolidationAgreementValidator defaultConsolidationAgreementValidator() {
        return new ConsolidationAgreementValidator(
                new ArrayList<>(List.of(
                        new ConsolidationAgreementCodeLengthRule(255),
                        new ConsolidationAgreementCategoryLengthRule(80),
                        new ConsolidationAgreementLabelLengthRule(16),
                        new ConsolidationAgreementRequiredCategoryRule("consolidation agreement needs a value"),
                        new ConsolidationAgreementRequiredCounterpartyRule("consolidation agreement needs an entry"))));
    }
}
