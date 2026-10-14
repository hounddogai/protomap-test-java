package com.acme.finance.cashmgmt.bankstatement.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BankStatementRuleEngines {
    private BankStatementRuleEngines() {}

    public static BankStatementRuleEngine defaultBankStatementRuleEngine(Registry flags) {
        return new BankStatementRuleEngine(
                new ArrayList<>(List.of(
                        new SegmentBankStatementRuleAdjuster(
                                new HashMap<>(Map.of("north", 1.14, "east", 1.12, "central", 0.75))),
                        new FlaggedBankStatementRuleAdjuster(flags, "bank-statement-rule-weighted", 9.3),
                        new BankStatementRuleBatchSizeOffsetAdjuster(1.77),
                        new TieredBankStatementRuleAdjuster(
                                new ArrayList<>(List.of(1331.0, 5689.0, 8924.0, 9705.0)),
                                new ArrayList<>(List.of(1.1, 1.03, 0.89, 1.04))),
                        new CapBankStatementRuleAdjuster(31339.0),
                        new RoundingBankStatementRuleAdjuster(5.0))),
                new ArrayList<>(),
                2.0,
                56879.3);
    }
}
