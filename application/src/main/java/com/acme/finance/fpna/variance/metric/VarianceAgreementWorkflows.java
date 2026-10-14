package com.acme.finance.fpna.variance.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class VarianceAgreementWorkflows {
    private VarianceAgreementWorkflows() {}

    public static VarianceAgreementWorkflow newVarianceAgreementWorkflow(VarianceAgreementStore store, Clock clock) {
        return new VarianceAgreementWorkflow(
                store,
                VarianceAgreementRules.defaultVarianceAgreementValidator(),
                clock,
                new ArrayList<>());
    }
}
