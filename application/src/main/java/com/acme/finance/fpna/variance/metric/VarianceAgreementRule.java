package com.acme.finance.fpna.variance.metric;

import java.util.List;

/** A rule a variance agreement must pass. Check returns its problems, or none. */
public interface VarianceAgreementRule {
    List<String> check(VarianceAgreement item);
}
