package com.acme.finance.cashmgmt.bankstatement.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalBankStatementReviewWorkflows {
    private RegionalBankStatementReviewWorkflows() {}

    public static RegionalBankStatementReviewService newRegionalBankStatementReviewService(RegionalBankStatementReviewStore store, Clock clock) {
        return new RegionalBankStatementReviewService(
                store,
                RegionalBankStatementReviewRules.defaultRegionalBankStatementReviewValidator(),
                clock,
                new ArrayList<>());
    }
}
