package com.acme.finance.regreport.statutoryreturn.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnLedgerEngines {
    private StatutoryReturnLedgerEngines() {}

    public static StatutoryReturnLedgerEngine defaultStatutoryReturnLedgerEngine(Registry flags) {
        return new StatutoryReturnLedgerEngine(
                new ArrayList<>(List.of(
                        new FlaggedStatutoryReturnLedgerAdjuster(flags, "statutory-return-ledger-batched", -2.7),
                        new PercentStatutoryReturnLedgerAdjuster(6.0),
                        new MinimumStatutoryReturnLedgerAdjuster(45.0),
                        new StatutoryReturnLedgerEndsAtOffsetAdjuster(0.1))),
                new ArrayList<>(),
                3.8,
                64950.7);
    }
}
