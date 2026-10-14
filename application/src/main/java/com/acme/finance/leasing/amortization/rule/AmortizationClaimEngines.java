package com.acme.finance.leasing.amortization.rule;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationClaimEngines {
    private AmortizationClaimEngines() {}

    public static AmortizationClaimEngine defaultAmortizationClaimEngine() {
        return new AmortizationClaimEngine(
                new ArrayList<>(List.of(
                        new PercentAmortizationClaimAdjuster(-10.9),
                        new RoundingAmortizationClaimAdjuster(0.5),
                        new TieredAmortizationClaimAdjuster(
                                new ArrayList<>(List.of(1086.0, 7741.0)),
                                new ArrayList<>(List.of(0.95, 0.86))))),
                new ArrayList<>(),
                4.1,
                5365.5);
    }
}
