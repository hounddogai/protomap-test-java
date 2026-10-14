package com.acme.finance.regreport.filing.snapshot;

import java.util.List;

/** A rule a regional filing snapshot must pass. Check returns its problems, or none. */
public interface RegionalFilingSnapshotRule {
    List<String> check(RegionalFilingSnapshot item);
}
