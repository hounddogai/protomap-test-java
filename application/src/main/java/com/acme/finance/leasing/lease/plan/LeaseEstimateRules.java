package com.acme.finance.leasing.lease.plan;

import java.util.ArrayList;
import java.util.List;

public final class LeaseEstimateRules {
    private LeaseEstimateRules() {}

    public static LeaseEstimateValidator defaultLeaseEstimateValidator() {
        return new LeaseEstimateValidator(
                new ArrayList<>(List.of(
                        new LeaseEstimateRequiredDescriptionRule("lease estimate needs a value"),
                        new LeaseEstimateRequiredLabelRule("lease estimate needs a value"),
                        new LeaseEstimateLabelLengthRule(16))));
    }
}
