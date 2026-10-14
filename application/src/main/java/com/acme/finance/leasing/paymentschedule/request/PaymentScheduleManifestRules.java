package com.acme.finance.leasing.paymentschedule.request;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleManifestRules {
    private PaymentScheduleManifestRules() {}

    public static PaymentScheduleManifestValidator defaultPaymentScheduleManifestValidator() {
        return new PaymentScheduleManifestValidator(
                new ArrayList<>(List.of(
                        new PaymentScheduleManifestEndsAtRangeRule(1000, 1000),
                        new PaymentScheduleManifestRequiredExternalRefRule("payment schedule manifest needs an entry"),
                        new PaymentScheduleManifestRequiredContactEmailRule("payment schedule manifest needs a value"),
                        new PaymentScheduleManifestAllowedEntityCodeRule(new ArrayList<>(List.of("global"))))));
    }
}
