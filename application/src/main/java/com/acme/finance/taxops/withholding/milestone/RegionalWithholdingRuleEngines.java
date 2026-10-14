package com.acme.finance.taxops.withholding.milestone;

import java.util.ArrayList;
import java.util.List;

public final class RegionalWithholdingRuleEngines {
    private RegionalWithholdingRuleEngines() {}

    public static RegionalWithholdingRuleEngine defaultRegionalWithholdingRuleEngine() {
        return new RegionalWithholdingRuleEngine(
                new ArrayList<>(List.of(
                        new MinimumRegionalWithholdingRuleAdjuster(46.5),
                        new PercentRegionalWithholdingRuleAdjuster(-23.8),
                        new RoundingRegionalWithholdingRuleAdjuster(5.0))),
                new ArrayList<>(),
                3.0,
                42336.7);
    }
}
