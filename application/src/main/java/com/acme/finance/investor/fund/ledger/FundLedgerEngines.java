package com.acme.finance.investor.fund.ledger;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FundLedgerEngines {
    private FundLedgerEngines() {}

    public static FundLedgerEngine defaultFundLedgerEngine(Registry flags) {
        return new FundLedgerEngine(
                new ArrayList<>(List.of(
                        new RoundingFundLedgerAdjuster(5.0),
                        new TieredFundLedgerAdjuster(
                                new ArrayList<>(List.of(3031.0, 5338.0, 8126.0)),
                                new ArrayList<>(List.of(0.89, 1.03, 1.19))),
                        new PercentFundLedgerAdjuster(15.4),
                        new MinimumFundLedgerAdjuster(48.2),
                        new CapFundLedgerAdjuster(1858.0),
                        new FlaggedFundLedgerAdjuster(flags, "fund-ledger-weighted", -1.0))),
                new ArrayList<>(),
                3.8,
                67612.6);
    }
}
