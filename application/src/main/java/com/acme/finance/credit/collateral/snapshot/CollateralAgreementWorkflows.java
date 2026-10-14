package com.acme.finance.credit.collateral.snapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CollateralAgreementWorkflows {
    private CollateralAgreementWorkflows() {}

    public static CollateralAgreementWorkflow newCollateralAgreementWorkflow(CollateralAgreementStore store, Clock clock) {
        return new CollateralAgreementWorkflow(
                store,
                CollateralAgreementRules.defaultCollateralAgreementValidator(),
                clock,
                new ArrayList<>());
    }
}
