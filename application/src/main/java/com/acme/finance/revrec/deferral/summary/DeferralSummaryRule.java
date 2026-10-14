package com.acme.finance.revrec.deferral.summary;

import java.util.List;

/** A rule a deferral summary must pass. Check returns its problems, or none. */
public interface DeferralSummaryRule {
    List<String> check(DeferralSummary item);
}
