package com.acme.finance.fpna.driver.driveragreement;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedDriverAgreementWorkflows {
    private CappedDriverAgreementWorkflows() {}

    public static CappedDriverAgreementWorkflow newCappedDriverAgreementWorkflow(CappedDriverAgreementStore store, Clock clock) {
        return new CappedDriverAgreementWorkflow(
                store,
                CappedDriverAgreementRules.defaultCappedDriverAgreementValidator(),
                clock,
                new ArrayList<>(),
                CappedDriverAgreementEngines.defaultCappedDriverAgreementEngine());
    }
}
