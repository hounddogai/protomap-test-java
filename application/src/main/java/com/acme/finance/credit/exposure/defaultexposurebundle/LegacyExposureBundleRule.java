package com.acme.finance.credit.exposure.defaultexposurebundle;

import java.util.List;

/** A rule a legacy exposure bundle must pass. Check returns its problems, or none. */
public interface LegacyExposureBundleRule {
    List<String> check(LegacyExposureBundle item);
}
