package com.acme.finance.revrec.deferral.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DeferralLedgerEngines {
    private DeferralLedgerEngines() {}

    public static DeferralLedgerEngine defaultDeferralLedgerEngine(Registry flags) {
        return new DeferralLedgerEngine(
                new ArrayList<>(List.of(
                        new FlaggedDeferralLedgerAdjuster(flags, "deferral-ledger-scheduled", -3.2),
                        new RoundingDeferralLedgerAdjuster(1.0),
                        new DeferralLedgerEndsAtOffsetAdjuster(1.94),
                        new TieredDeferralLedgerAdjuster(
                                new ArrayList<>(List.of(3227.0, 4806.0)),
                                new ArrayList<>(List.of(1.06, 1.03))))),
                new ArrayList<>(),
                2.1,
                62835.1);
    }
}
