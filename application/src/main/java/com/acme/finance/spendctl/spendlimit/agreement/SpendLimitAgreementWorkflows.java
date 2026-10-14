package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SpendLimitAgreementWorkflows {
    private SpendLimitAgreementWorkflows() {}

    public static SpendLimitAgreementCoordinator newSpendLimitAgreementCoordinator(SpendLimitAgreementStore store, Clock clock) {
        return new SpendLimitAgreementCoordinator(
                store,
                SpendLimitAgreementRules.defaultSpendLimitAgreementValidator(),
                clock,
                new ArrayList<>(),
                SpendLimitAgreementEngines.defaultSpendLimitAgreementEngine());
    }
}
