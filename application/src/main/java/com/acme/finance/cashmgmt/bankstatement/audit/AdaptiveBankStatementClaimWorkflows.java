package com.acme.finance.cashmgmt.bankstatement.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveBankStatementClaimWorkflows {
    private AdaptiveBankStatementClaimWorkflows() {}

    public static AdaptiveBankStatementClaimService newAdaptiveBankStatementClaimService(AdaptiveBankStatementClaimStore store, Clock clock) {
        return new AdaptiveBankStatementClaimService(
                store,
                AdaptiveBankStatementClaimRules.defaultAdaptiveBankStatementClaimValidator(),
                clock,
                new ArrayList<>());
    }
}
