package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PendingBankStatementClaimWorkflows {
    private PendingBankStatementClaimWorkflows() {}

    public static PendingBankStatementClaimManager newPendingBankStatementClaimManager(PendingBankStatementClaimStore store, Clock clock, Registry flags) {
        return new PendingBankStatementClaimManager(
                store,
                PendingBankStatementClaimRules.defaultPendingBankStatementClaimValidator(),
                clock,
                new ArrayList<>(),
                PendingBankStatementClaimEngines.defaultPendingBankStatementClaimEngine(flags));
    }
}
