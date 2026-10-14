package com.acme.finance.cashmgmt.pool.threshold;

import java.util.ArrayList;
import java.util.List;

public final class PoolRecordRules {
    private PoolRecordRules() {}

    public static PoolRecordValidator defaultPoolRecordValidator() {
        return new PoolRecordValidator(
                new ArrayList<>(List.of(
                        new PoolRecordRequiredCodeRule("pool record needs a value"),
                        new PoolRecordArchivedGuardRule(5.5),
                        new PoolRecordAllowedLabelRule(new ArrayList<>(List.of("default", "tiered", "seasonal"))),
                        new PoolRecordLabelLengthRule(64),
                        new PoolRecordCodePrefixRule("OPS"),
                        new PoolRecordCodeLengthRule(32))));
    }
}
