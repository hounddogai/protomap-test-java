package com.acme.finance.taxops.provision.exception;

import java.util.ArrayList;
import java.util.List;

public final class RegionalProvisionExceptionRules {
    private RegionalProvisionExceptionRules() {}

    public static RegionalProvisionExceptionValidator defaultRegionalProvisionExceptionValidator() {
        return new RegionalProvisionExceptionValidator(
                new ArrayList<>(List.of(
                        new RegionalProvisionExceptionCodePrefixRule("OPS"),
                        new RegionalProvisionExceptionValueDateRangeRule(3600, 86400),
                        new RegionalProvisionExceptionRequiredCodeRule("regional provision exception needs a value"),
                        new RegionalProvisionExceptionRequiredReviewerRule("regional provision exception needs this field"))));
    }
}
