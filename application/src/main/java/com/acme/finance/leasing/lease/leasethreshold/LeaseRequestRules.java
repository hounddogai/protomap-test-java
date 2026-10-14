package com.acme.finance.leasing.lease.leasethreshold;

import java.util.ArrayList;
import java.util.List;

public final class LeaseRequestRules {
    private LeaseRequestRules() {}

    public static LeaseRequestValidator defaultLeaseRequestValidator() {
        return new LeaseRequestValidator(
                new ArrayList<>(List.of(
                        new LeaseRequestRequiredUnitRule("lease request needs this field"),
                        new LeaseRequestCodeLengthRule(1000),
                        new LeaseRequestInterestRateRangeRule(1.0, 4558.1),
                        new LeaseRequestRequiredCodeRule("lease request needs this field"))));
    }
}
