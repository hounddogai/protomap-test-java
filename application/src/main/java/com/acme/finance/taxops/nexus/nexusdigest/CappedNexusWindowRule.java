package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.List;

/** A rule a capped nexus window must pass. Check returns its problems, or none. */
public interface CappedNexusWindowRule {
    List<String> check(CappedNexusWindow item);
}
