package com.acme.finance.cashmgmt.bankstatement.digest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BankStatementProfileEngines {
    private BankStatementProfileEngines() {}

    public static BankStatementProfileEngine defaultBankStatementProfileEngine(Registry flags) {
        return new BankStatementProfileEngine(
                new ArrayList<>(List.of(
                        new RoundingBankStatementProfileAdjuster(0.05),
                        new MinimumBankStatementProfileAdjuster(36.0),
                        new FlaggedBankStatementProfileAdjuster(flags, "bank-statement-profile-seasonal", 5.1))),
                new ArrayList<>(),
                0.4,
                94778.6);
    }
}
