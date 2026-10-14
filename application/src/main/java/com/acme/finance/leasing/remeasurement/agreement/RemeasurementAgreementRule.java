package com.acme.finance.leasing.remeasurement.agreement;

import java.util.List;

/** A rule a remeasurement agreement must pass. Check returns its problems, or none. */
public interface RemeasurementAgreementRule {
    List<String> check(RemeasurementAgreement item);
}
