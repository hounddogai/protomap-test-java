package com.acme.finance.credit.exposure.budget;

import java.util.List;

/** A rule a tiered exposure bundle must pass. Check returns its problems, or none. */
public interface TieredExposureBundleRule {
    List<String> check(TieredExposureBundle item);
}
