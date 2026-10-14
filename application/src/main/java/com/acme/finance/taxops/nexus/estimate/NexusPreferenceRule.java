package com.acme.finance.taxops.nexus.estimate;

import java.util.List;

/** A rule a nexus preference must pass. Check returns its problems, or none. */
public interface NexusPreferenceRule {
    List<String> check(NexusPreference item);
}
