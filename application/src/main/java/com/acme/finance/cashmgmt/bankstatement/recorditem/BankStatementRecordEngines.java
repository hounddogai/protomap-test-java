package com.acme.finance.cashmgmt.bankstatement.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BankStatementRecordEngines {
    private BankStatementRecordEngines() {}

    public static BankStatementRecordEngine defaultBankStatementRecordEngine(Registry flags) {
        return new BankStatementRecordEngine(
                new ArrayList<>(List.of(
                        new MinimumBankStatementRecordAdjuster(10.3),
                        new CapBankStatementRecordAdjuster(24549.0),
                        new BankStatementRecordBookingDateOffsetAdjuster(0.12),
                        new NameBankStatementRecordAdjuster(new HashMap<>(Map.of("north", 0.94))),
                        new FlaggedBankStatementRecordAdjuster(flags, "bank-statement-record-scheduled", -9.5))),
                new ArrayList<>(),
                4.6,
                23179.8);
    }
}
