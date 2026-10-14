package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.ArrayList;
import java.util.List;

public final class ManualEliminationRollupRules {
    private ManualEliminationRollupRules() {}

    public static ManualEliminationRollupValidator defaultManualEliminationRollupValidator() {
        return new ManualEliminationRollupValidator(
                new ArrayList<>(List.of(
                        new ManualEliminationRollupRequiredCodeRule("manual elimination rollup needs an entry"),
                        new ManualEliminationRollupRequiredNameRule("manual elimination rollup needs this field"),
                        new ManualEliminationRollupRequiredCountryRule("manual elimination rollup needs a value"),
                        new ManualEliminationRollupCurrencyLengthRule(86400),
                        new ManualEliminationRollupCodePrefixRule("ACM"))));
    }
}
