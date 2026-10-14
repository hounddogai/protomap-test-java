package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BankStatementPolicyEngines {
    private BankStatementPolicyEngines() {}

    public static BankStatementPolicyEngine defaultBankStatementPolicyEngine(Registry flags) {
        return new BankStatementPolicyEngine(
                new ArrayList<>(List.of(
                        new TieredBankStatementPolicyAdjuster(
                                new ArrayList<>(List.of(3691.0, 7499.0, 8622.0)),
                                new ArrayList<>(List.of(1.08, 0.84, 0.89))),
                        new MinimumBankStatementPolicyAdjuster(43.0),
                        new PercentBankStatementPolicyAdjuster(17.0),
                        new FlaggedBankStatementPolicyAdjuster(flags, "bank-statement-policy-global", -3.6))),
                new ArrayList<>(),
                0.5,
                55940.9);
    }
}
