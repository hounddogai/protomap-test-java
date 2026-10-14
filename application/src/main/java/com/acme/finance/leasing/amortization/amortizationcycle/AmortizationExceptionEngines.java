package com.acme.finance.leasing.amortization.amortizationcycle;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationExceptionEngines {
    private AmortizationExceptionEngines() {}

    public static AmortizationExceptionEngine defaultAmortizationExceptionEngine() {
        return new AmortizationExceptionEngine(
                new ArrayList<>(List.of(
                        new MinimumAmortizationExceptionAdjuster(12.6),
                        new AmortizationExceptionExpiresAtOffsetAdjuster(1.64),
                        new CapAmortizationExceptionAdjuster(15362.0))),
                new ArrayList<>(),
                3.5,
                68405.3);
    }
}
