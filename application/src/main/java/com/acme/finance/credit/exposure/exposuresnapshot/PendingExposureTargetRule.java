package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.List;

/** A rule a pending exposure target must pass. Check returns its problems, or none. */
public interface PendingExposureTargetRule {
    List<String> check(PendingExposureTarget item);
}
