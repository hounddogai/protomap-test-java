package com.acme.finance.fpna.planversion.versionrollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PlanVersionAuditEngines {
    private PlanVersionAuditEngines() {}

    public static PlanVersionAuditEngine defaultPlanVersionAuditEngine(Registry flags) {
        return new PlanVersionAuditEngine(
                new ArrayList<>(List.of(
                        new FlaggedPlanVersionAuditAdjuster(flags, "plan-version-audit-primary", 0.8),
                        new TieredPlanVersionAuditAdjuster(
                                new ArrayList<>(List.of(979.0, 1513.0, 1946.0, 3630.0)),
                                new ArrayList<>(List.of(1.07, 0.86, 0.86, 1.16))),
                        new CapPlanVersionAuditAdjuster(31357.0),
                        new MinimumPlanVersionAuditAdjuster(47.1))),
                new ArrayList<>(),
                4.4,
                6180.5);
    }
}
