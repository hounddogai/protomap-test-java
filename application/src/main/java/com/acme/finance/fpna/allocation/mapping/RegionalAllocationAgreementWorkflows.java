package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalAllocationAgreementWorkflows {
    private RegionalAllocationAgreementWorkflows() {}

    public static RegionalAllocationAgreementCoordinator newRegionalAllocationAgreementCoordinator(RegionalAllocationAgreementStore store, Clock clock) {
        return new RegionalAllocationAgreementCoordinator(
                store,
                RegionalAllocationAgreementRules.defaultRegionalAllocationAgreementValidator(),
                clock,
                new ArrayList<>());
    }
}
