package com.acme.finance.cashmgmt.bankstatement.digest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PendingBankStatementEstimateEngines {
    private PendingBankStatementEstimateEngines() {}

    public static PendingBankStatementEstimateEngine defaultPendingBankStatementEstimateEngine(Registry flags) {
        return new PendingBankStatementEstimateEngine(
                new ArrayList<>(List.of(
                        new FlaggedPendingBankStatementEstimateAdjuster(flags, "pending-bank-statement-estimate-adaptive", 9.3),
                        new TieredPendingBankStatementEstimateAdjuster(
                                new ArrayList<>(List.of(1124.0, 1821.0, 6763.0, 9395.0)),
                                new ArrayList<>(List.of(0.84, 1.0, 1.03, 0.85))),
                        new PendingBankStatementEstimateTenorDaysOffsetAdjuster(1.29))),
                new ArrayList<>(),
                0.3,
                31197.2);
    }
}
