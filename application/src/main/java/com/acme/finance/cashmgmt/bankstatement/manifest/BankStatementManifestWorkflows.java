package com.acme.finance.cashmgmt.bankstatement.manifest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BankStatementManifestWorkflows {
    private BankStatementManifestWorkflows() {}

    public static BankStatementManifestCoordinator newBankStatementManifestCoordinator(BankStatementManifestStore store, Clock clock, Registry flags) {
        return new BankStatementManifestCoordinator(
                store,
                BankStatementManifestRules.defaultBankStatementManifestValidator(),
                clock,
                new ArrayList<>(),
                BankStatementManifestEngines.defaultBankStatementManifestEngine(flags));
    }
}
