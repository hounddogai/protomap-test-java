package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PendingHeadcountPlanLedgerEngines {
    private PendingHeadcountPlanLedgerEngines() {}

    public static PendingHeadcountPlanLedgerEngine defaultPendingHeadcountPlanLedgerEngine(Registry flags) {
        return new PendingHeadcountPlanLedgerEngine(
                new ArrayList<>(List.of(
                        new CapPendingHeadcountPlanLedgerAdjuster(41937.0),
                        new MinimumPendingHeadcountPlanLedgerAdjuster(11.7),
                        new FlaggedPendingHeadcountPlanLedgerAdjuster(flags, "pending-headcount-plan-ledger-seasonal", -3.8),
                        new PercentPendingHeadcountPlanLedgerAdjuster(-4.4))),
                new ArrayList<>(),
                3.8,
                39075.0);
    }
}
