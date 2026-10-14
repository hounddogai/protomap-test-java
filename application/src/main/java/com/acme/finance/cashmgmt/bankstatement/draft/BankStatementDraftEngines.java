package com.acme.finance.cashmgmt.bankstatement.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BankStatementDraftEngines {
    private BankStatementDraftEngines() {}

    public static BankStatementDraftEngine defaultBankStatementDraftEngine(Registry flags) {
        return new BankStatementDraftEngine(
                new ArrayList<>(List.of(
                        new TieredBankStatementDraftAdjuster(
                                new ArrayList<>(List.of(1902.0, 3705.0)),
                                new ArrayList<>(List.of(0.97, 0.87))),
                        new LocaleBankStatementDraftAdjuster(new HashMap<>(Map.of("retail", 1.21))),
                        new BankStatementDraftBookingDateOffsetAdjuster(1.4),
                        new CapBankStatementDraftAdjuster(9563.0),
                        new FlaggedBankStatementDraftAdjuster(flags, "bank-statement-draft-tiered", -6.5),
                        new RoundingBankStatementDraftAdjuster(1.0))),
                new ArrayList<>(),
                4.0,
                69864.4);
    }
}
