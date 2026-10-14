package com.acme.finance.leasing.lease.rollup;

import java.util.ArrayList;
import java.util.List;

public final class LeaseTargetRules {
    private LeaseTargetRules() {}

    public static LeaseTargetValidator defaultLeaseTargetValidator() {
        return new LeaseTargetValidator(
                new ArrayList<>(List.of(
                        new LeaseTargetCodeLengthRule(255),
                        new LeaseTargetPrincipalRangeRule(0.7, 4225.0),
                        new LeaseTargetVisibleGuardRule(6.4))));
    }
}
