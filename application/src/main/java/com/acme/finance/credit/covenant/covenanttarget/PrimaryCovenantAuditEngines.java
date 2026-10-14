package com.acme.finance.credit.covenant.covenanttarget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryCovenantAuditEngines {
    private PrimaryCovenantAuditEngines() {}

    public static PrimaryCovenantAuditEngine defaultPrimaryCovenantAuditEngine(Registry flags) {
        return new PrimaryCovenantAuditEngine(
                new ArrayList<>(List.of(
                        new PercentPrimaryCovenantAuditAdjuster(24.5),
                        new FlaggedPrimaryCovenantAuditAdjuster(flags, "primary-covenant-audit-regional", 0.0),
                        new MinimumPrimaryCovenantAuditAdjuster(12.8),
                        new PrimaryCovenantAuditVersionOffsetAdjuster(0.5))),
                new ArrayList<>(),
                2.8,
                38381.6);
    }
}
