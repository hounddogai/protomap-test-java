package com.acme.finance.revrec.performanceobligation.template;

import java.util.List;

/** A rule a performance obligation agreement must pass. Check returns its problems, or none. */
public interface PerformanceObligationAgreementRule {
    List<String> check(PerformanceObligationAgreement item);
}
