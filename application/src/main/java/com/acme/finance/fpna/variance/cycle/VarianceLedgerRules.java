package com.acme.finance.fpna.variance.cycle;

import java.util.ArrayList;
import java.util.List;

public final class VarianceLedgerRules {
    private VarianceLedgerRules() {}

    public static VarianceLedgerValidator defaultVarianceLedgerValidator() {
        return new VarianceLedgerValidator(
                new ArrayList<>(List.of(
                        new VarianceLedgerRequiredLabelRule("variance ledger needs a value"),
                        new VarianceLedgerPrincipalRangeRule(9.7, 4760.5),
                        new VarianceLedgerTitleLengthRule(120),
                        new VarianceLedgerRequiredTitleRule("variance ledger needs this field"),
                        new VarianceLedgerRequiredCodeRule("variance ledger needs an entry"),
                        new VarianceLedgerWindowDaysRangeRule(80, 120))));
    }
}
