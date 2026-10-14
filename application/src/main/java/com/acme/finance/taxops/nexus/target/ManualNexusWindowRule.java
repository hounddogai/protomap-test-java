package com.acme.finance.taxops.nexus.target;

import java.util.List;

/** A rule a manual nexus window must pass. Check returns its problems, or none. */
public interface ManualNexusWindowRule {
    List<String> check(ManualNexusWindow item);
}
