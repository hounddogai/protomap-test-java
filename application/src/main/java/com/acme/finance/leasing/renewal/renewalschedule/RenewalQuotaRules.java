package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.ArrayList;
import java.util.List;

public final class RenewalQuotaRules {
    private RenewalQuotaRules() {}

    public static RenewalQuotaValidator defaultRenewalQuotaValidator() {
        return new RenewalQuotaValidator(
                new ArrayList<>(List.of(
                        new RenewalQuotaRequiredLocaleRule("renewal quota needs this field"),
                        new RenewalQuotaCodeLengthRule(255),
                        new RenewalQuotaAllowedGlAccountRule(new ArrayList<>(List.of("legacy", "adaptive", "batched"))),
                        new RenewalQuotaRequiredCodeRule("renewal quota needs this field"))));
    }
}
