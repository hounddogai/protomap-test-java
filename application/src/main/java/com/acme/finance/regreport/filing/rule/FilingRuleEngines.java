package com.acme.finance.regreport.filing.rule;

import java.util.ArrayList;
import java.util.List;

public final class FilingRuleEngines {
    private FilingRuleEngines() {}

    public static FilingRuleEngine defaultFilingRuleEngine() {
        return new FilingRuleEngine(
                new ArrayList<>(List.of(
                        new RoundingFilingRuleAdjuster(0.05),
                        new PercentFilingRuleAdjuster(-1.5),
                        new MinimumFilingRuleAdjuster(31.2),
                        new TieredFilingRuleAdjuster(
                                new ArrayList<>(List.of(5857.0, 5919.0, 6918.0, 9516.0)),
                                new ArrayList<>(List.of(1.19, 1.13, 1.1, 0.96))))),
                new ArrayList<>(),
                2.4,
                69506.2);
    }
}
