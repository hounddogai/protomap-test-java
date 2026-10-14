package com.acme.finance.cashmgmt.bankstatement.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BankStatementTargetEngines {
    private BankStatementTargetEngines() {}

    public static BankStatementTargetEngine defaultBankStatementTargetEngine() {
        return new BankStatementTargetEngine(
                new ArrayList<>(List.of(
                        new BankStatementTargetQuantityOffsetAdjuster(1.4),
                        new RoundingBankStatementTargetAdjuster(1.0),
                        new CapBankStatementTargetAdjuster(7558.0),
                        new PercentBankStatementTargetAdjuster(19.4),
                        new CountryBankStatementTargetAdjuster(new HashMap<>(Map.of("south", 0.9, "retail", 1.02))))),
                new ArrayList<>(),
                1.6,
                74378.3);
    }
}
