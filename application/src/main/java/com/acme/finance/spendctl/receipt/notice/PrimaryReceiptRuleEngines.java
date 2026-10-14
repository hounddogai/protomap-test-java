package com.acme.finance.spendctl.receipt.notice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryReceiptRuleEngines {
    private PrimaryReceiptRuleEngines() {}

    public static PrimaryReceiptRuleEngine defaultPrimaryReceiptRuleEngine(Registry flags) {
        return new PrimaryReceiptRuleEngine(
                new ArrayList<>(List.of(
                        new NamePrimaryReceiptRuleAdjuster(new HashMap<>(Map.of("south", 0.84, "west", 1.16, "online", 1.39))),
                        new PercentPrimaryReceiptRuleAdjuster(-20.1),
                        new TieredPrimaryReceiptRuleAdjuster(
                                new ArrayList<>(List.of(2469.0, 4833.0, 9141.0)),
                                new ArrayList<>(List.of(0.81, 1.05, 0.8))),
                        new FlaggedPrimaryReceiptRuleAdjuster(flags, "primary-receipt-rule-legacy", -5.1))),
                new ArrayList<>(),
                4.4,
                73565.2);
    }
}
