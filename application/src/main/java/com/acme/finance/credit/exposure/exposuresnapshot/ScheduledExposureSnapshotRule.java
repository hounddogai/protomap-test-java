package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.List;

/** A rule a scheduled exposure snapshot must pass. Check returns its problems, or none. */
public interface ScheduledExposureSnapshotRule {
    List<String> check(ScheduledExposureSnapshot item);
}
