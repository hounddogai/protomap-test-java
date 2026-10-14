package com.acme.finance.investor.distribution.manifest;

import java.util.ArrayList;
import java.util.List;

public final class DistributionAuditRules {
    private DistributionAuditRules() {}

    public static DistributionAuditValidator defaultDistributionAuditValidator() {
        return new DistributionAuditValidator(
                new ArrayList<>(List.of(
                        new DistributionAuditRequiredCodeRule("distribution audit needs this field"),
                        new DistributionAuditRequiredDescriptionRule("distribution audit needs an entry"),
                        new DistributionAuditRequiredNameRule("distribution audit needs this field"),
                        new DistributionAuditCodePrefixRule("REF"))));
    }
}
