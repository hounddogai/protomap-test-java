package com.acme.finance.closeops.accrual.ledger;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AccrualLedgerEngines {
    private AccrualLedgerEngines() {}

    public static AccrualLedgerEngine defaultAccrualLedgerEngine(Registry flags) {
        return new AccrualLedgerEngine(
                new ArrayList<>(List.of(
                        new MinimumAccrualLedgerAdjuster(10.0),
                        new CapAccrualLedgerAdjuster(5153.0),
                        new FlaggedAccrualLedgerAdjuster(flags, "accrual-ledger-primary", 4.7),
                        new PercentAccrualLedgerAdjuster(-1.4))),
                new ArrayList<>(),
                0.1,
                43404.5);
    }
}
