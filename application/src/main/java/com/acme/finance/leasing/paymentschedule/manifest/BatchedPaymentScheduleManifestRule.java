package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.List;

/** A rule a batched payment schedule manifest must pass. Check returns its problems, or none. */
public interface BatchedPaymentScheduleManifestRule {
    List<String> check(BatchedPaymentScheduleManifest item);
}
