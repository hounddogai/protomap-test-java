package com.acme.finance.credit.exposure.exposurebundle;

import java.util.List;

/** A rule a adaptive exposure bundle must pass. Check returns its problems, or none. */
public interface AdaptiveExposureBundleRule {
    List<String> check(AdaptiveExposureBundle item);
}
