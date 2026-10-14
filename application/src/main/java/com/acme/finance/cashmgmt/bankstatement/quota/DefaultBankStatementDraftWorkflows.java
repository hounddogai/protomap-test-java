package com.acme.finance.cashmgmt.bankstatement.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DefaultBankStatementDraftWorkflows {
    private DefaultBankStatementDraftWorkflows() {}

    public static DefaultBankStatementDraftDesk newDefaultBankStatementDraftDesk(DefaultBankStatementDraftStore store, Clock clock) {
        return new DefaultBankStatementDraftDesk(
                store,
                DefaultBankStatementDraftRules.defaultDefaultBankStatementDraftValidator(),
                clock,
                new ArrayList<>());
    }
}
