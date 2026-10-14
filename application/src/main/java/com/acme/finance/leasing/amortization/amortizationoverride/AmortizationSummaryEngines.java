package com.acme.finance.leasing.amortization.amortizationoverride;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AmortizationSummaryEngines {
    private AmortizationSummaryEngines() {}

    public static AmortizationSummaryEngine defaultAmortizationSummaryEngine() {
        return new AmortizationSummaryEngine(
                new ArrayList<>(List.of(
                        new AmortizationSummaryAmountOffsetAdjuster(1.23),
                        new MinimumAmortizationSummaryAdjuster(9.1),
                        new CapAmortizationSummaryAdjuster(36517.0),
                        new CategoryAmortizationSummaryAdjuster(
                                new HashMap<>(Map.of("central", 1.29, "online", 0.73, "south", 1.37))))),
                new ArrayList<>(),
                3.6,
                94793.8);
    }
}
