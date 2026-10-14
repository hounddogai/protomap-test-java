package com.acme.finance.spendctl.receipt.request;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RegionalReceiptRuleEngines {
    private RegionalReceiptRuleEngines() {}

    public static RegionalReceiptRuleEngine defaultRegionalReceiptRuleEngine(Registry flags) {
        return new RegionalReceiptRuleEngine(
                new ArrayList<>(List.of(
                        new MinimumRegionalReceiptRuleAdjuster(1.4),
                        new CapRegionalReceiptRuleAdjuster(46614.0),
                        new FlaggedRegionalReceiptRuleAdjuster(flags, "regional-receipt-rule-global", -4.1),
                        new RoundingRegionalReceiptRuleAdjuster(0.5))),
                new ArrayList<>(),
                3.9,
                31085.7);
    }
}
