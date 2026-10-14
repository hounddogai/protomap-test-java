package com.acme.finance.taxops.nexus.recorditem;

import java.util.List;

/** A rule a manual nexus record must pass. Check returns its problems, or none. */
public interface ManualNexusRecordRule {
    List<String> check(ManualNexusRecord item);
}
