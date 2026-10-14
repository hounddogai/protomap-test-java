package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BankStatementAllocationWorkflows {
    private BankStatementAllocationWorkflows() {}

    public static BankStatementAllocationDesk newBankStatementAllocationDesk(BankStatementAllocationStore store, Clock clock) {
        return new BankStatementAllocationDesk(
                store,
                BankStatementAllocationRules.defaultBankStatementAllocationValidator(),
                clock,
                new ArrayList<>());
    }
}
