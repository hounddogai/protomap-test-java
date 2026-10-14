package com.acme.finance.taxops.taxlot.schedule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxLotLedgerEngines {
    private TaxLotLedgerEngines() {}

    public static TaxLotLedgerEngine defaultTaxLotLedgerEngine(Registry flags) {
        return new TaxLotLedgerEngine(
                new ArrayList<>(List.of(
                        new RoundingTaxLotLedgerAdjuster(0.5),
                        new MinimumTaxLotLedgerAdjuster(12.0),
                        new FlaggedTaxLotLedgerAdjuster(flags, "tax-lot-ledger-capped", 6.7),
                        new PercentTaxLotLedgerAdjuster(-12.9),
                        new TieredTaxLotLedgerAdjuster(
                                new ArrayList<>(List.of(3531.0, 4937.0, 7875.0)),
                                new ArrayList<>(List.of(0.92, 1.03, 0.96))),
                        new LabelTaxLotLedgerAdjuster(new HashMap<>(Map.of("west", 1.14))))),
                new ArrayList<>(),
                4.4,
                27200.6);
    }
}
