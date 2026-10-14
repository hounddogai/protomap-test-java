package com.acme.finance.leasing.rightofuse.segment;

import java.util.List;

/** A rule a right of use snapshot must pass. Check returns its problems, or none. */
public interface RightOfUseSnapshotRule {
    List<String> check(RightOfUseSnapshot item);
}
