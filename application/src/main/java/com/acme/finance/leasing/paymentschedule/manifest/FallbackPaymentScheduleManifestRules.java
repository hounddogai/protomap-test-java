package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.ArrayList;
import java.util.List;

public final class FallbackPaymentScheduleManifestRules {
    private FallbackPaymentScheduleManifestRules() {}

    public static FallbackPaymentScheduleManifestValidator defaultFallbackPaymentScheduleManifestValidator() {
        return new FallbackPaymentScheduleManifestValidator(
                new ArrayList<>(List.of(
                        new FallbackPaymentScheduleManifestExternalRefLengthRule(86400),
                        new FallbackPaymentScheduleManifestRequiredLabelRule(
                                "fallback payment schedule manifest needs this field"),
                        new FallbackPaymentScheduleManifestRequiredExternalRefRule(
                                "fallback payment schedule manifest needs an entry"),
                        new FallbackPaymentScheduleManifestInterestRateRangeRule(2.2, 3798.0))));
    }
}
