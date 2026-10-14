package com.acme.finance.investor.distribution.policy;

import java.util.List;

/** A rule a distribution agreement must pass. Check returns its problems, or none. */
public interface DistributionAgreementRule {
    List<String> check(DistributionAgreement item);
}
