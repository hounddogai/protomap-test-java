package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.ArrayList;
import java.util.List;

public final class DistributionQuotaRules {
    private DistributionQuotaRules() {}

    public static DistributionQuotaValidator defaultDistributionQuotaValidator() {
        return new DistributionQuotaValidator(
                new ArrayList<>(List.of(
                        new DistributionQuotaRequiredLabelRule("distribution quota needs a value"),
                        new DistributionQuotaSummaryLengthRule(120),
                        new DistributionQuotaCodeLengthRule(86400),
                        new DistributionQuotaRequiredCodeRule("distribution quota needs this field"))));
    }
}
