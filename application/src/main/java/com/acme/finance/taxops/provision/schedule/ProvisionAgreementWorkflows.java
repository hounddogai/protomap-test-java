package com.acme.finance.taxops.provision.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ProvisionAgreementWorkflows {
    private ProvisionAgreementWorkflows() {}

    public static ProvisionAgreementDesk newProvisionAgreementDesk(ProvisionAgreementStore store, Clock clock) {
        return new ProvisionAgreementDesk(
                store,
                ProvisionAgreementRules.defaultProvisionAgreementValidator(),
                clock,
                new ArrayList<>());
    }
}
