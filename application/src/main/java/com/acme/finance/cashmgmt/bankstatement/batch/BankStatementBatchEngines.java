package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementBatchEngines {
    private BankStatementBatchEngines() {}

    public static BankStatementBatchEngine defaultBankStatementBatchEngine() {
        return new BankStatementBatchEngine(
                new ArrayList<>(List.of(
                        new BankStatementBatchAmountOffsetAdjuster(1.03),
                        new CapBankStatementBatchAdjuster(7948.0),
                        new MinimumBankStatementBatchAdjuster(8.5))),
                new ArrayList<>(),
                4.3,
                56492.6);
    }
}
