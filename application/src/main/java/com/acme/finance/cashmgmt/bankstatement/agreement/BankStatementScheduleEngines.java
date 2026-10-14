package com.acme.finance.cashmgmt.bankstatement.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BankStatementScheduleEngines {
    private BankStatementScheduleEngines() {}

    public static BankStatementScheduleEngine defaultBankStatementScheduleEngine(Registry flags) {
        return new BankStatementScheduleEngine(
                new ArrayList<>(List.of(
                        new PercentBankStatementScheduleAdjuster(13.2),
                        new FlaggedBankStatementScheduleAdjuster(flags, "bank-statement-schedule-global", 6.1),
                        new NameBankStatementScheduleAdjuster(new HashMap<>(Map.of("online", 1.35, "south", 1.38))),
                        new RoundingBankStatementScheduleAdjuster(0.5))),
                new ArrayList<>(),
                0.3,
                33298.7);
    }
}
