package com.acme.finance.closeops.elimination.quota;

import java.util.List;

/** A rule a elimination digest must pass. Check returns its problems, or none. */
public interface EliminationDigestRule {
    List<String> check(EliminationDigest item);
}
