package com.acme.finance.closeops.accrual.digest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AccrualAgreementWorkflows {
    private AccrualAgreementWorkflows() {}

    public static AccrualAgreementManager newAccrualAgreementManager(AccrualAgreementStore store, Clock clock, Registry flags) {
        return new AccrualAgreementManager(
                store,
                AccrualAgreementRules.defaultAccrualAgreementValidator(),
                clock,
                new ArrayList<>(),
                AccrualAgreementEngines.defaultAccrualAgreementEngine(flags));
    }
}
