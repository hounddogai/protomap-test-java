package com.acme.finance.cashmgmt.bankstatement.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedBankStatementDigestWorkflows {
    private CappedBankStatementDigestWorkflows() {}

    public static CappedBankStatementDigestService newCappedBankStatementDigestService(CappedBankStatementDigestStore store, Clock clock) {
        return new CappedBankStatementDigestService(
                store,
                CappedBankStatementDigestRules.defaultCappedBankStatementDigestValidator(),
                clock,
                new ArrayList<>());
    }
}
