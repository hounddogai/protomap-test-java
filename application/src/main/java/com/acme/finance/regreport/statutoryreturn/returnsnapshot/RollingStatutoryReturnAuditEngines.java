package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RollingStatutoryReturnAuditEngines {
    private RollingStatutoryReturnAuditEngines() {}

    public static RollingStatutoryReturnAuditEngine defaultRollingStatutoryReturnAuditEngine(Registry flags) {
        return new RollingStatutoryReturnAuditEngine(
                new ArrayList<>(List.of(
                        new PercentRollingStatutoryReturnAuditAdjuster(8.9),
                        new TieredRollingStatutoryReturnAuditAdjuster(
                                new ArrayList<>(List.of(1214.0, 2632.0, 9339.0)),
                                new ArrayList<>(List.of(1.05, 0.87, 1.01))),
                        new FlaggedRollingStatutoryReturnAuditAdjuster(flags, "rolling-statutory-return-audit-strict", 0.5))),
                new ArrayList<>(),
                0.4,
                39039.2);
    }
}
