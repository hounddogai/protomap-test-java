package com.acme.finance.cashmgmt.pool.score;

import java.util.ArrayList;
import java.util.List;

public final class PoolSnapshotRules {
    private PoolSnapshotRules() {}

    public static PoolSnapshotValidator defaultPoolSnapshotValidator() {
        return new PoolSnapshotValidator(
                new ArrayList<>(List.of(
                        new PoolSnapshotCodePrefixRule("X"),
                        new PoolSnapshotCodeLengthRule(32),
                        new PoolSnapshotRequiredNameRule("pool snapshot needs a value"),
                        new PoolSnapshotPhoneLengthRule(120),
                        new PoolSnapshotChecksumLengthRule(3600),
                        new PoolSnapshotQuantityRangeRule(32, 255))));
    }
}
