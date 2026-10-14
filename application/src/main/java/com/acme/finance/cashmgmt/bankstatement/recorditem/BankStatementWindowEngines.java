package com.acme.finance.cashmgmt.bankstatement.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BankStatementWindowEngines {
    private BankStatementWindowEngines() {}

    public static BankStatementWindowEngine defaultBankStatementWindowEngine(Registry flags) {
        return new BankStatementWindowEngine(
                new ArrayList<>(List.of(
                        new FlaggedBankStatementWindowAdjuster(flags, "bank-statement-window-scheduled", -5.6),
                        new RoundingBankStatementWindowAdjuster(0.5),
                        new MinimumBankStatementWindowAdjuster(25.4))),
                new ArrayList<>(),
                3.5,
                98099.2);
    }
}
