package com.acme.finance.taxops.nexus.overrideitem;

import java.util.List;

/** A rule a batched nexus profile must pass. Check returns its problems, or none. */
public interface BatchedNexusProfileRule {
    List<String> check(BatchedNexusProfile item);
}
