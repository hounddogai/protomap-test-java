package com.acme.finance.investor.capitalcall.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualCapitalCallAgreementWorkflows {
    private ManualCapitalCallAgreementWorkflows() {}

    public static ManualCapitalCallAgreementWorkflow newManualCapitalCallAgreementWorkflow(ManualCapitalCallAgreementStore store, Clock clock) {
        return new ManualCapitalCallAgreementWorkflow(
                store,
                ManualCapitalCallAgreementRules.defaultManualCapitalCallAgreementValidator(),
                clock,
                new ArrayList<>());
    }
}
