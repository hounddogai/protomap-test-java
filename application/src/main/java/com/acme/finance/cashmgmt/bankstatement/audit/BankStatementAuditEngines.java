package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BankStatementAuditEngines {
    private BankStatementAuditEngines() {}

    public static BankStatementAuditEngine defaultBankStatementAuditEngine() {
        return new BankStatementAuditEngine(
                new ArrayList<>(List.of(
                        new BankStatementAuditAmountOffsetAdjuster(1.8),
                        new CapBankStatementAuditAdjuster(6711.0),
                        new ChannelBankStatementAuditAdjuster(new HashMap<>(Map.of("south", 0.92, "west", 0.73))))),
                new ArrayList<>(),
                0.7,
                7869.6);
    }
}
