package com.acme.finance.revrec.performanceobligation.cycle;

import java.util.List;

/** A rule a pending performance obligation agreement must pass. Check returns its problems, or none. */
public interface PendingPerformanceObligationAgreementRule {
    List<String> check(PendingPerformanceObligationAgreement item);
}
