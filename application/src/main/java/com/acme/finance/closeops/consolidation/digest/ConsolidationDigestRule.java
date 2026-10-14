package com.acme.finance.closeops.consolidation.digest;

import java.util.List;

/** A rule a consolidation digest must pass. Check returns its problems, or none. */
public interface ConsolidationDigestRule {
    List<String> check(ConsolidationDigest item);
}
