package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LegacyBankStatementRuleEngines {
    private LegacyBankStatementRuleEngines() {}

    public static LegacyBankStatementRuleEngine defaultLegacyBankStatementRuleEngine(Registry flags) {
        return new LegacyBankStatementRuleEngine(
                new ArrayList<>(List.of(
                        new FlaggedLegacyBankStatementRuleAdjuster(flags, "legacy-bank-statement-rule-adaptive", 6.1),
                        new CapLegacyBankStatementRuleAdjuster(23612.0),
                        new TieredLegacyBankStatementRuleAdjuster(
                                new ArrayList<>(List.of(6263.0, 7895.0, 8435.0)),
                                new ArrayList<>(List.of(1.11, 1.15, 1.05))),
                        new PercentLegacyBankStatementRuleAdjuster(10.0))),
                new ArrayList<>(),
                1.8,
                90229.8);
    }
}
