package com.acme.finance.taxops.taxreturn.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalTaxReturnLedgerEngines {
    private GlobalTaxReturnLedgerEngines() {}

    public static GlobalTaxReturnLedgerEngine defaultGlobalTaxReturnLedgerEngine() {
        return new GlobalTaxReturnLedgerEngine(
                new ArrayList<>(List.of(
                        new GlobalTaxReturnLedgerPrincipalOffsetAdjuster(1.67),
                        new MinimumGlobalTaxReturnLedgerAdjuster(10.0),
                        new LabelGlobalTaxReturnLedgerAdjuster(new HashMap<>(Map.of("north", 1.22))))),
                new ArrayList<>(),
                1.8,
                63207.3);
    }
}
