package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.List;

/** A rule a fallback payment schedule manifest must pass. Check returns its problems, or none. */
public interface FallbackPaymentScheduleManifestRule {
    List<String> check(FallbackPaymentScheduleManifest item);
}
