package com.acme.finance.closeops.consolidation.target;

import java.util.List;

/** A rule a consolidation manifest must pass. Check returns its problems, or none. */
public interface ConsolidationManifestRule {
    List<String> check(ConsolidationManifest item);
}
