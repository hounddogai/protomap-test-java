package com.acme.finance.credit.exposure.claim;

import java.util.ArrayList;
import java.util.List;

public final class ExposureQuotaRules {
    private ExposureQuotaRules() {}

    public static ExposureQuotaValidator defaultExposureQuotaValidator() {
        return new ExposureQuotaValidator(
                new ArrayList<>(List.of(
                        new ExposureQuotaPrincipalRangeRule(6.3, 4248.1),
                        new ExposureQuotaThresholdRangeRule(3.6, 2732.9),
                        new ExposureQuotaLabelLengthRule(1000))));
    }
}
