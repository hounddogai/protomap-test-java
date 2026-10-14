package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BankStatementBundleEngines {
    private BankStatementBundleEngines() {}

    public static BankStatementBundleEngine defaultBankStatementBundleEngine(Registry flags) {
        return new BankStatementBundleEngine(
                new ArrayList<>(List.of(
                        new FlaggedBankStatementBundleAdjuster(flags, "bank-statement-bundle-lenient", -8.3),
                        new BankStatementBundleMarginOffsetAdjuster(1.81),
                        new TieredBankStatementBundleAdjuster(
                                new ArrayList<>(List.of(476.0, 2837.0, 3541.0, 5433.0)),
                                new ArrayList<>(List.of(1.17, 1.01, 1.09, 0.91))),
                        new MinimumBankStatementBundleAdjuster(24.4))),
                new ArrayList<>(),
                1.1,
                96319.3);
    }
}
