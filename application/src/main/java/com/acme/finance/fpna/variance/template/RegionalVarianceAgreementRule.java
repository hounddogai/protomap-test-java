package com.acme.finance.fpna.variance.template;

import java.util.List;

/** A rule a regional variance agreement must pass. Check returns its problems, or none. */
public interface RegionalVarianceAgreementRule {
    List<String> check(RegionalVarianceAgreement item);
}
