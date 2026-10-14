package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CreditLineRuleEngines {
    private CreditLineRuleEngines() {}

    public static CreditLineRuleEngine defaultCreditLineRuleEngine(Registry flags) {
        return new CreditLineRuleEngine(
                new ArrayList<>(List.of(
                        new FlaggedCreditLineRuleAdjuster(flags, "credit-line-rule-rolling", 3.6),
                        new RoundingCreditLineRuleAdjuster(1.0),
                        new PercentCreditLineRuleAdjuster(0.4),
                        new RegionCreditLineRuleAdjuster(new HashMap<>(Map.of("east", 0.73))))),
                new ArrayList<>(),
                3.3,
                58426.8);
    }
}
