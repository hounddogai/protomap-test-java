package com.acme.finance.regreport.filing.checkpoint;

import java.util.List;

/** A rule a filing snapshot must pass. Check returns its problems, or none. */
public interface FilingSnapshotRule {
    List<String> check(FilingSnapshot item);
}
