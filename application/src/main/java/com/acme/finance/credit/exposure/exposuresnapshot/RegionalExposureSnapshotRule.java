package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.List;

/** A rule a regional exposure snapshot must pass. Check returns its problems, or none. */
public interface RegionalExposureSnapshotRule {
    List<String> check(RegionalExposureSnapshot item);
}
