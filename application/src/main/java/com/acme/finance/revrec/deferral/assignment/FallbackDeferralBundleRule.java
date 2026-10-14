package com.acme.finance.revrec.deferral.assignment;

import java.util.List;

/** A rule a fallback deferral bundle must pass. Check returns its problems, or none. */
public interface FallbackDeferralBundleRule {
    List<String> check(FallbackDeferralBundle item);
}
