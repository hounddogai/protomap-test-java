package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CovenantAuditEngines {
    private CovenantAuditEngines() {}

    public static CovenantAuditEngine defaultCovenantAuditEngine(Registry flags) {
        return new CovenantAuditEngine(
                new ArrayList<>(List.of(
                        new TieredCovenantAuditAdjuster(
                                new ArrayList<>(List.of(2511.0, 5156.0, 5234.0)),
                                new ArrayList<>(List.of(1.18, 1.16, 1.15))),
                        new FlaggedCovenantAuditAdjuster(flags, "covenant-audit-pending", 4.9),
                        new PercentCovenantAuditAdjuster(19.2),
                        new RoundingCovenantAuditAdjuster(5.0),
                        new MinimumCovenantAuditAdjuster(34.9),
                        new CovenantAuditInterestRateOffsetAdjuster(1.22))),
                new ArrayList<>(),
                4.5,
                23222.0);
    }
}
