package com.acme.finance.revrec.deferral.assignment;

import java.util.List;

/** A rule a deferral digest must pass. Check returns its problems, or none. */
public interface DeferralDigestRule {
    List<String> check(DeferralDigest item);
}
