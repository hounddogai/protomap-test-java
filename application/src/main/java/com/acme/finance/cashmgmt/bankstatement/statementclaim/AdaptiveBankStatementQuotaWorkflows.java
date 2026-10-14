package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveBankStatementQuotaWorkflows {
    private AdaptiveBankStatementQuotaWorkflows() {}

    public static AdaptiveBankStatementQuotaDesk newAdaptiveBankStatementQuotaDesk(AdaptiveBankStatementQuotaStore store, Clock clock) {
        return new AdaptiveBankStatementQuotaDesk(
                store,
                AdaptiveBankStatementQuotaRules.defaultAdaptiveBankStatementQuotaValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveBankStatementQuotaEngines.defaultAdaptiveBankStatementQuotaEngine());
    }
}
