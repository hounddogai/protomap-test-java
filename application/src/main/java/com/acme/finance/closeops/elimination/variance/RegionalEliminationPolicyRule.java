package com.acme.finance.closeops.elimination.variance;

import java.util.List;

/** A rule a regional elimination policy must pass. Check returns its problems, or none. */
public interface RegionalEliminationPolicyRule {
    List<String> check(RegionalEliminationPolicy item);
}
