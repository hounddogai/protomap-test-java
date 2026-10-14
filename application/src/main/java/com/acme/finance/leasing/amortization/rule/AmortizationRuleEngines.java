package com.acme.finance.leasing.amortization.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AmortizationRuleEngines {
    private AmortizationRuleEngines() {}

    public static AmortizationRuleEngine defaultAmortizationRuleEngine(Registry flags) {
        return new AmortizationRuleEngine(
                new ArrayList<>(List.of(
                        new TieredAmortizationRuleAdjuster(
                                new ArrayList<>(List.of(4517.0, 9245.0)),
                                new ArrayList<>(List.of(1.07, 1.16))),
                        new AmortizationRuleCreatedAtOffsetAdjuster(1.93),
                        new PercentAmortizationRuleAdjuster(19.5),
                        new FlaggedAmortizationRuleAdjuster(flags, "amortization-rule-pending", 1.4))),
                new ArrayList<>(),
                3.2,
                62673.8);
    }
}
