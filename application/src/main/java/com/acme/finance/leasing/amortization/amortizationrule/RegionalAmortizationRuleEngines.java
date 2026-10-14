package com.acme.finance.leasing.amortization.amortizationrule;

import java.util.ArrayList;
import java.util.List;

public final class RegionalAmortizationRuleEngines {
    private RegionalAmortizationRuleEngines() {}

    public static RegionalAmortizationRuleEngine defaultRegionalAmortizationRuleEngine() {
        return new RegionalAmortizationRuleEngine(
                new ArrayList<>(List.of(
                        new MinimumRegionalAmortizationRuleAdjuster(26.3),
                        new CapRegionalAmortizationRuleAdjuster(46700.0),
                        new RoundingRegionalAmortizationRuleAdjuster(0.1))),
                new ArrayList<>(),
                2.3,
                58947.7);
    }
}
