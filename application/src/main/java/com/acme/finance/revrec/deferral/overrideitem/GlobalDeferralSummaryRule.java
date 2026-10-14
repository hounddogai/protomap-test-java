package com.acme.finance.revrec.deferral.overrideitem;

import java.util.List;

/** A rule a global deferral summary must pass. Check returns its problems, or none. */
public interface GlobalDeferralSummaryRule {
    List<String> check(GlobalDeferralSummary item);
}
