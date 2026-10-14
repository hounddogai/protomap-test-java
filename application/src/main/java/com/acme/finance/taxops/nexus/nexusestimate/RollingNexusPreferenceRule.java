package com.acme.finance.taxops.nexus.nexusestimate;

import java.util.List;

/** A rule a rolling nexus preference must pass. Check returns its problems, or none. */
public interface RollingNexusPreferenceRule {
    List<String> check(RollingNexusPreference item);
}
