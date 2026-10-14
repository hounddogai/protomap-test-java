package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AmortizationLedgerEngines {
    private AmortizationLedgerEngines() {}

    public static AmortizationLedgerEngine defaultAmortizationLedgerEngine() {
        return new AmortizationLedgerEngine(
                new ArrayList<>(List.of(
                        new PercentAmortizationLedgerAdjuster(21.4),
                        new LabelAmortizationLedgerAdjuster(
                                new HashMap<>(Map.of("online", 1.38, "central", 0.99, "south", 0.93))),
                        new TieredAmortizationLedgerAdjuster(
                                new ArrayList<>(List.of(6948.0, 8250.0, 9506.0, 9888.0)),
                                new ArrayList<>(List.of(0.96, 0.9, 1.03, 0.94))))),
                new ArrayList<>(),
                0.7,
                25653.9);
    }
}
