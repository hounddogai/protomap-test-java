package com.acme.finance.taxops.nexus.threshold;

import java.util.List;

/** A rule a tiered nexus profile must pass. Check returns its problems, or none. */
public interface TieredNexusProfileRule {
    List<String> check(TieredNexusProfile item);
}
