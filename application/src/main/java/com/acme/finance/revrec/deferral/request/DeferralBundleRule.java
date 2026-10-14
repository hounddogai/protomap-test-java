package com.acme.finance.revrec.deferral.request;

import java.util.List;

/** A rule a deferral bundle must pass. Check returns its problems, or none. */
public interface DeferralBundleRule {
    List<String> check(DeferralBundle item);
}
