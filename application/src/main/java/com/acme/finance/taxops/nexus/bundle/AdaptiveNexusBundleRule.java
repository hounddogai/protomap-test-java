package com.acme.finance.taxops.nexus.bundle;

import java.util.List;

/** A rule a adaptive nexus bundle must pass. Check returns its problems, or none. */
public interface AdaptiveNexusBundleRule {
    List<String> check(AdaptiveNexusBundle item);
}
