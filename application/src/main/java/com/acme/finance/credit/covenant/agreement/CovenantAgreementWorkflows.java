package com.acme.finance.credit.covenant.agreement;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CovenantAgreementWorkflows {
    private CovenantAgreementWorkflows() {}

    public static CovenantAgreementManager newCovenantAgreementManager(CovenantAgreementStore store, Clock clock, Registry flags) {
        return new CovenantAgreementManager(
                store,
                CovenantAgreementRules.defaultCovenantAgreementValidator(),
                clock,
                new ArrayList<>(),
                CovenantAgreementEngines.defaultCovenantAgreementEngine(flags));
    }
}
