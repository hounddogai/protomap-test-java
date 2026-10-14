package com.acme.finance.revrec.performanceobligation.milestone;

import java.util.List;

/** A rule a lenient performance obligation agreement must pass. Check returns its problems, or none. */
public interface LenientPerformanceObligationAgreementRule {
    List<String> check(LenientPerformanceObligationAgreement item);
}
