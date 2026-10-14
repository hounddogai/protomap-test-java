package com.acme.finance.leasing.lease.threshold;

import java.util.ArrayList;
import java.util.List;

public final class DefaultLeaseTargetRules {
    private DefaultLeaseTargetRules() {}

    public static DefaultLeaseTargetValidator defaultDefaultLeaseTargetValidator() {
        return new DefaultLeaseTargetValidator(
                new ArrayList<>(List.of(
                        new DefaultLeaseTargetUnitLengthRule(80),
                        new DefaultLeaseTargetLabelLengthRule(16),
                        new DefaultLeaseTargetGlAccountLengthRule(16),
                        new DefaultLeaseTargetRequiredUnitRule("default lease target needs an entry"),
                        new DefaultLeaseTargetRequiredCodeRule("default lease target needs this field"))));
    }
}
