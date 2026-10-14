package com.acme.finance.credit.exposure.manifest;

import java.util.ArrayList;
import java.util.List;

public final class ExposureAllocationRules {
    private ExposureAllocationRules() {}

    public static ExposureAllocationValidator defaultExposureAllocationValidator() {
        return new ExposureAllocationValidator(
                new ArrayList<>(List.of(
                        new ExposureAllocationRequiredContactEmailRule("exposure allocation needs an entry"),
                        new ExposureAllocationAllowedContactEmailRule(new ArrayList<>(List.of("fallback"))),
                        new ExposureAllocationFiscalPeriodLengthRule(16))));
    }
}
