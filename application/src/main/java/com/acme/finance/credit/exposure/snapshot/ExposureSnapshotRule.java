package com.acme.finance.credit.exposure.snapshot;

import java.util.List;

/** A rule a exposure snapshot must pass. Check returns its problems, or none. */
public interface ExposureSnapshotRule {
    List<String> check(ExposureSnapshot item);
}
