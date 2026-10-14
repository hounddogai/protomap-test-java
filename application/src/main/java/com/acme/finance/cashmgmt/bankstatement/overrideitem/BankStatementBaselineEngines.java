package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BankStatementBaselineEngines {
    private BankStatementBaselineEngines() {}

    public static BankStatementBaselineEngine defaultBankStatementBaselineEngine(Registry flags) {
        return new BankStatementBaselineEngine(
                new ArrayList<>(List.of(
                        new LabelBankStatementBaselineAdjuster(new HashMap<>(Map.of("west", 0.8, "south", 0.74, "east", 0.71))),
                        new TieredBankStatementBaselineAdjuster(
                                new ArrayList<>(List.of(5243.0, 8017.0, 8703.0, 9013.0)),
                                new ArrayList<>(List.of(1.02, 0.87, 1.19, 1.14))),
                        new FlaggedBankStatementBaselineAdjuster(flags, "bank-statement-baseline-tiered", 2.2))),
                new ArrayList<>(),
                1.0,
                82547.0);
    }
}
