package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BankStatementExceptionEngines {
    private BankStatementExceptionEngines() {}

    public static BankStatementExceptionEngine defaultBankStatementExceptionEngine(Registry flags) {
        return new BankStatementExceptionEngine(
                new ArrayList<>(List.of(
                        new UnitBankStatementExceptionAdjuster(new HashMap<>(Map.of("east", 1.33, "west", 0.76))),
                        new FlaggedBankStatementExceptionAdjuster(flags, "bank-statement-exception-global", 2.5),
                        new PercentBankStatementExceptionAdjuster(-5.0),
                        new CapBankStatementExceptionAdjuster(8756.0),
                        new TieredBankStatementExceptionAdjuster(
                                new ArrayList<>(List.of(6265.0, 9463.0, 9965.0)),
                                new ArrayList<>(List.of(0.81, 0.86, 0.98))))),
                new ArrayList<>(),
                2.5,
                34352.5);
    }
}
