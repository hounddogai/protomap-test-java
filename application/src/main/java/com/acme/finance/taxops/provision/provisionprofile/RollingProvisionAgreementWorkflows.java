package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RollingProvisionAgreementWorkflows {
    private RollingProvisionAgreementWorkflows() {}

    public static RollingProvisionAgreementManager newRollingProvisionAgreementManager(RollingProvisionAgreementStore store, Clock clock, Registry flags) {
        return new RollingProvisionAgreementManager(
                store,
                RollingProvisionAgreementRules.defaultRollingProvisionAgreementValidator(),
                clock,
                new ArrayList<>(),
                RollingProvisionAgreementEngines.defaultRollingProvisionAgreementEngine(flags));
    }
}
