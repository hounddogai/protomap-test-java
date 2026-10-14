package com.acme.finance.leasing.paymentschedule.request;

import java.util.List;

/** A rule a payment schedule manifest must pass. Check returns its problems, or none. */
public interface PaymentScheduleManifestRule {
    List<String> check(PaymentScheduleManifest item);
}
