package com.acme.finance.cashmgmt.pool.rollup;

import java.util.ArrayList;
import java.util.List;

public final class PoolPreferenceRules {
    private PoolPreferenceRules() {}

    public static PoolPreferenceValidator defaultPoolPreferenceValidator() {
        return new PoolPreferenceValidator(
                new ArrayList<>(List.of(
                        new PoolPreferenceCounterpartyLengthRule(3600),
                        new PoolPreferenceLedgerCodeLengthRule(80),
                        new PoolPreferenceRequiredCodeRule("pool preference needs an entry"),
                        new PoolPreferenceCodeLengthRule(86400))));
    }
}
