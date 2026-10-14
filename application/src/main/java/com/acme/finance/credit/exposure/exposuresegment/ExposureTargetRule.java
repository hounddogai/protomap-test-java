package com.acme.finance.credit.exposure.exposuresegment;

import java.util.List;

/** A rule a exposure target must pass. Check returns its problems, or none. */
public interface ExposureTargetRule {
    List<String> check(ExposureTarget item);
}
