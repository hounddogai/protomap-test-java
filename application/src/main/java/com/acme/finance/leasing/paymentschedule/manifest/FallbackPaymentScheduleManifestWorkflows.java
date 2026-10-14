package com.acme.finance.leasing.paymentschedule.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackPaymentScheduleManifestWorkflows {
    private FallbackPaymentScheduleManifestWorkflows() {}

    public static FallbackPaymentScheduleManifestService newFallbackPaymentScheduleManifestService(FallbackPaymentScheduleManifestStore store, Clock clock) {
        return new FallbackPaymentScheduleManifestService(
                store,
                FallbackPaymentScheduleManifestRules.defaultFallbackPaymentScheduleManifestValidator(),
                clock,
                new ArrayList<>(),
                FallbackPaymentScheduleManifestEngines.defaultFallbackPaymentScheduleManifestEngine());
    }
}
