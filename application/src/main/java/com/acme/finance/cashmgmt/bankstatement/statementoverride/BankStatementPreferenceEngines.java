package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BankStatementPreferenceEngines {
    private BankStatementPreferenceEngines() {}

    public static BankStatementPreferenceEngine defaultBankStatementPreferenceEngine(Registry flags) {
        return new BankStatementPreferenceEngine(
                new ArrayList<>(List.of(
                        new PercentBankStatementPreferenceAdjuster(-22.4),
                        new LabelBankStatementPreferenceAdjuster(
                                new HashMap<>(Map.of("west", 0.98, "central", 1.0, "retail", 0.9))),
                        new FlaggedBankStatementPreferenceAdjuster(flags, "bank-statement-preference-scheduled", -2.4))),
                new ArrayList<>(),
                0.7,
                96877.8);
    }
}
