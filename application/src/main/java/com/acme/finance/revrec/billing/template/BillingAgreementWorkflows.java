package com.acme.finance.revrec.billing.template;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BillingAgreementWorkflows {
    private BillingAgreementWorkflows() {}

    public static BillingAgreementManager newBillingAgreementManager(BillingAgreementStore store, Clock clock, Registry flags) {
        return new BillingAgreementManager(
                store,
                BillingAgreementRules.defaultBillingAgreementValidator(),
                clock,
                new ArrayList<>(),
                BillingAgreementEngines.defaultBillingAgreementEngine(flags));
    }
}
