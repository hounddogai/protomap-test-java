package com.acme.finance.taxops.nexus.overrideitem;

import java.util.List;

/** A rule a nexus override must pass. Check returns its problems, or none. */
public interface NexusOverrideRule {
    List<String> check(NexusOverride item);
}
