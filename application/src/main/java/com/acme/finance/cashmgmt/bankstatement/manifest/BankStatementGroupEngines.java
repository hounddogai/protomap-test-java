package com.acme.finance.cashmgmt.bankstatement.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BankStatementGroupEngines {
    private BankStatementGroupEngines() {}

    public static BankStatementGroupEngine defaultBankStatementGroupEngine(Registry flags) {
        return new BankStatementGroupEngine(
                new ArrayList<>(List.of(
                        new MinimumBankStatementGroupAdjuster(29.2),
                        new FlaggedBankStatementGroupAdjuster(flags, "bank-statement-group-rolling", -1.2),
                        new TieredBankStatementGroupAdjuster(
                                new ArrayList<>(List.of(2943.0, 3489.0, 9547.0, 9896.0)),
                                new ArrayList<>(List.of(1.17, 1.15, 1.01, 1.15))),
                        new BankStatementGroupCostOffsetAdjuster(1.43),
                        new CapBankStatementGroupAdjuster(4248.0),
                        new PercentBankStatementGroupAdjuster(3.7))),
                new ArrayList<>(),
                4.9,
                46314.2);
    }
}
