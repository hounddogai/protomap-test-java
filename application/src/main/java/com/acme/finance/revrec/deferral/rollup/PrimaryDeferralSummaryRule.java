package com.acme.finance.revrec.deferral.rollup;

import java.util.List;

/** A rule a primary deferral summary must pass. Check returns its problems, or none. */
public interface PrimaryDeferralSummaryRule {
    List<String> check(PrimaryDeferralSummary item);
}
