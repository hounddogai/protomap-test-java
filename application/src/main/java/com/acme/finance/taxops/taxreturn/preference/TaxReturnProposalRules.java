package com.acme.finance.taxops.taxreturn.preference;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnProposalRules {
    private TaxReturnProposalRules() {}

    public static TaxReturnProposalValidator defaultTaxReturnProposalValidator() {
        return new TaxReturnProposalValidator(
                new ArrayList<>(List.of(
                        new TaxReturnProposalCounterpartyLengthRule(32),
                        new TaxReturnProposalRequiredCodeRule("tax return proposal needs a value"),
                        new TaxReturnProposalSequenceRangeRule(16, 64))));
    }
}
