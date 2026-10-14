package com.acme.finance.spendctl.spendlimit.exception;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SpendLimitAuditEngines {
    private SpendLimitAuditEngines() {}

    public static SpendLimitAuditEngine defaultSpendLimitAuditEngine(Registry flags) {
        return new SpendLimitAuditEngine(
                new ArrayList<>(List.of(
                        new FlaggedSpendLimitAuditAdjuster(flags, "spend-limit-audit-lenient", -5.4),
                        new SpendLimitAuditGraceDaysOffsetAdjuster(1.94),
                        new SegmentSpendLimitAuditAdjuster(new HashMap<>(Map.of("east", 0.93, "south", 0.77))))),
                new ArrayList<>(),
                0.2,
                60978.1);
    }
}
