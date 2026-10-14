package com.acme.finance.taxops.provision.request;

import java.util.ArrayList;
import java.util.List;

public final class FallbackProvisionRecordRules {
    private FallbackProvisionRecordRules() {}

    public static FallbackProvisionRecordValidator defaultFallbackProvisionRecordValidator() {
        return new FallbackProvisionRecordValidator(
                new ArrayList<>(List.of(
                        new FallbackProvisionRecordAllowedRegionRule(new ArrayList<>()),
                        new FallbackProvisionRecordActiveGuardRule(6.8),
                        new FallbackProvisionRecordCodePrefixRule("ACM"))));
    }
}
