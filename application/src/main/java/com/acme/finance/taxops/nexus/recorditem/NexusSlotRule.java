package com.acme.finance.taxops.nexus.recorditem;

import java.util.List;

/** A rule a nexus slot must pass. Check returns its problems, or none. */
public interface NexusSlotRule {
    List<String> check(NexusSlot item);
}
