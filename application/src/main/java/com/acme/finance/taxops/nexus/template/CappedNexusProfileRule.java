package com.acme.finance.taxops.nexus.template;

import java.util.List;

/** A rule a capped nexus profile must pass. Check returns its problems, or none. */
public interface CappedNexusProfileRule {
    List<String> check(CappedNexusProfile item);
}
