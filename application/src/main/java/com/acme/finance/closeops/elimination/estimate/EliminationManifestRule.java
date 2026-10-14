package com.acme.finance.closeops.elimination.estimate;

import java.util.List;

/** A rule a elimination manifest must pass. Check returns its problems, or none. */
public interface EliminationManifestRule {
    List<String> check(EliminationManifest item);
}
