package com.acme.finance.leasing.renewal.schedule;

import java.util.List;

/** A rule a weighted renewal agreement must pass. Check returns its problems, or none. */
public interface WeightedRenewalAgreementRule {
    List<String> check(WeightedRenewalAgreement item);
}
