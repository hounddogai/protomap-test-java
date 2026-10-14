package com.acme.finance.taxops.taxreturn.returnpolicy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientTaxReturnLedgerEngines {
    private LenientTaxReturnLedgerEngines() {}

    public static LenientTaxReturnLedgerEngine defaultLenientTaxReturnLedgerEngine(Registry flags) {
        return new LenientTaxReturnLedgerEngine(
                new ArrayList<>(List.of(
                        new TieredLenientTaxReturnLedgerAdjuster(
                                new ArrayList<>(List.of(6425.0, 9591.0)),
                                new ArrayList<>(List.of(1.04, 0.9))),
                        new FlaggedLenientTaxReturnLedgerAdjuster(flags, "lenient-tax-return-ledger-scheduled", 7.3),
                        new NameLenientTaxReturnLedgerAdjuster(new HashMap<>(Map.of("south", 0.78, "north", 0.74))))),
                new ArrayList<>(),
                4.3,
                13817.1);
    }
}
