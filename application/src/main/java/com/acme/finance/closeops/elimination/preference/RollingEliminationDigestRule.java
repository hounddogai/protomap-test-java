package com.acme.finance.closeops.elimination.preference;

import java.util.List;

/** A rule a rolling elimination digest must pass. Check returns its problems, or none. */
public interface RollingEliminationDigestRule {
    List<String> check(RollingEliminationDigest item);
}
