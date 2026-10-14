package com.acme.finance.cashmgmt.bankstatement.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BankStatementManifestEngines {
    private BankStatementManifestEngines() {}

    public static BankStatementManifestEngine defaultBankStatementManifestEngine(Registry flags) {
        return new BankStatementManifestEngine(
                new ArrayList<>(List.of(
                        new PercentBankStatementManifestAdjuster(13.1),
                        new TieredBankStatementManifestAdjuster(
                                new ArrayList<>(List.of(622.0, 3049.0, 6094.0)),
                                new ArrayList<>(List.of(0.94, 0.95, 1.08))),
                        new BankStatementManifestThresholdOffsetAdjuster(1.07),
                        new FlaggedBankStatementManifestAdjuster(flags, "bank-statement-manifest-rolling", -9.3),
                        new RoundingBankStatementManifestAdjuster(5.0))),
                new ArrayList<>(),
                2.1,
                23808.3);
    }
}
