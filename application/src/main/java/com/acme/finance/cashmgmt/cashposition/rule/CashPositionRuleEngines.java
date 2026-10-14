package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionRuleEngines {
    private CashPositionRuleEngines() {}

    public static CashPositionRuleEngine defaultCashPositionRuleEngine() {
        return new CashPositionRuleEngine(
                new ArrayList<>(List.of(
                        new RoundingCashPositionRuleAdjuster(0.1),
                        new CashPositionRulePrincipalOffsetAdjuster(1.38),
                        new TieredCashPositionRuleAdjuster(
                                new ArrayList<>(List.of(3668.0, 5500.0, 5688.0)),
                                new ArrayList<>(List.of(0.89, 0.89, 1.07))),
                        new CapCashPositionRuleAdjuster(21878.0))),
                new ArrayList<>(),
                0.9,
                42055.8);
    }
}
