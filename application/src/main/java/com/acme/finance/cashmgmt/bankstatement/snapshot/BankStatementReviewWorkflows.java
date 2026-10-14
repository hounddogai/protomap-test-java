package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BankStatementReviewWorkflows {
    private BankStatementReviewWorkflows() {}

    public static BankStatementReviewCoordinator newBankStatementReviewCoordinator(BankStatementReviewStore store, Clock clock) {
        return new BankStatementReviewCoordinator(
                store,
                BankStatementReviewRules.defaultBankStatementReviewValidator(),
                clock,
                new ArrayList<>());
    }
}
