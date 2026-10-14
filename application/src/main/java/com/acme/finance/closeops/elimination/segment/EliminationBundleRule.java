package com.acme.finance.closeops.elimination.segment;

import java.util.List;

/** A rule a elimination bundle must pass. Check returns its problems, or none. */
public interface EliminationBundleRule {
    List<String> check(EliminationBundle item);
}
