package com.acme.finance.cashmgmt.bankstatement.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackBankStatementRequestWorkflows {
    private FallbackBankStatementRequestWorkflows() {}

    public static FallbackBankStatementRequestCoordinator newFallbackBankStatementRequestCoordinator(FallbackBankStatementRequestStore store, Clock clock) {
        return new FallbackBankStatementRequestCoordinator(
                store,
                FallbackBankStatementRequestRules.defaultFallbackBankStatementRequestValidator(),
                clock,
                new ArrayList<>());
    }
}
