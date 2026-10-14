package com.acme.finance.revrec.performanceobligation.mapping;

import java.util.List;

/** A rule a global performance obligation agreement must pass. Check returns its problems, or none. */
public interface GlobalPerformanceObligationAgreementRule {
    List<String> check(GlobalPerformanceObligationAgreement item);
}
