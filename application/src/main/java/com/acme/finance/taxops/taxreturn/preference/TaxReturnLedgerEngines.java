package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TaxReturnLedgerEngines {
    private TaxReturnLedgerEngines() {}

    public static TaxReturnLedgerEngine defaultTaxReturnLedgerEngine(Registry flags) {
        return new TaxReturnLedgerEngine(
                new ArrayList<>(List.of(
                        new PercentTaxReturnLedgerAdjuster(1.7),
                        new TaxReturnLedgerEndsAtOffsetAdjuster(0.95),
                        new FlaggedTaxReturnLedgerAdjuster(flags, "tax-return-ledger-global", 2.4),
                        new TieredTaxReturnLedgerAdjuster(
                                new ArrayList<>(List.of(89.0, 3381.0, 5325.0)),
                                new ArrayList<>(List.of(1.06, 1.01, 0.88))),
                        new RoundingTaxReturnLedgerAdjuster(0.25),
                        new MinimumTaxReturnLedgerAdjuster(27.5))),
                new ArrayList<>(),
                0.1,
                56763.1);
    }
}
