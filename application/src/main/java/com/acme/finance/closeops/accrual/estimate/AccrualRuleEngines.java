package com.acme.finance.closeops.accrual.estimate;

import java.util.ArrayList;
import java.util.List;

public final class AccrualRuleEngines {
    private AccrualRuleEngines() {}

    public static AccrualRuleEngine defaultAccrualRuleEngine() {
        return new AccrualRuleEngine(
                new ArrayList<>(List.of(
                        new RoundingAccrualRuleAdjuster(1.0),
                        new PercentAccrualRuleAdjuster(-6.7),
                        new CapAccrualRuleAdjuster(33384.0),
                        new MinimumAccrualRuleAdjuster(25.1))),
                new ArrayList<>(),
                3.7,
                45636.7);
    }
}
