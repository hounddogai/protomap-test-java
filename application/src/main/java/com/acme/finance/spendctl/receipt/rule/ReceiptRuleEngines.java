package com.acme.finance.spendctl.receipt.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReceiptRuleEngines {
    private ReceiptRuleEngines() {}

    public static ReceiptRuleEngine defaultReceiptRuleEngine(Registry flags) {
        return new ReceiptRuleEngine(
                new ArrayList<>(List.of(
                        new FlaggedReceiptRuleAdjuster(flags, "receipt-rule-regional", 5.1),
                        new UnitReceiptRuleAdjuster(new HashMap<>(Map.of("south", 0.79, "north", 0.89))),
                        new RoundingReceiptRuleAdjuster(0.1))),
                new ArrayList<>(),
                2.4,
                92424.9);
    }
}
