package com.acme.finance.leasing.lease.threshold;

import java.util.ArrayList;
import java.util.List;

public final class LeaseQuotaRules {
    private LeaseQuotaRules() {}

    public static LeaseQuotaValidator defaultLeaseQuotaValidator() {
        return new LeaseQuotaValidator(
                new ArrayList<>(List.of(
                        new LeaseQuotaCategoryLengthRule(1000),
                        new LeaseQuotaCodePrefixRule("OPS"),
                        new LeaseQuotaRequiredCodeRule("lease quota needs this field"),
                        new LeaseQuotaRequiredLabelRule("lease quota needs a value"))));
    }
}
