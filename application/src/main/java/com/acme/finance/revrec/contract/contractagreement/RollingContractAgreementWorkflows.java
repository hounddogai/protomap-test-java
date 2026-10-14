package com.acme.finance.revrec.contract.contractagreement;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingContractAgreementWorkflows {
    private RollingContractAgreementWorkflows() {}

    public static RollingContractAgreementWorkflow newRollingContractAgreementWorkflow(RollingContractAgreementStore store, Clock clock) {
        return new RollingContractAgreementWorkflow(
                store,
                RollingContractAgreementRules.defaultRollingContractAgreementValidator(),
                clock,
                new ArrayList<>(),
                RollingContractAgreementEngines.defaultRollingContractAgreementEngine());
    }
}
