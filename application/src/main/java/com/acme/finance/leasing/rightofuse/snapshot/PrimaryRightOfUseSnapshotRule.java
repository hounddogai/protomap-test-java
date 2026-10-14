package com.acme.finance.leasing.rightofuse.snapshot;

import java.util.List;

/** A rule a primary right of use snapshot must pass. Check returns its problems, or none. */
public interface PrimaryRightOfUseSnapshotRule {
    List<String> check(PrimaryRightOfUseSnapshot item);
}
