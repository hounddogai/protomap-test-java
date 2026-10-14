package com.acme.finance.credit.exposure.allocation;

import java.util.List;

/** A rule a exposure bundle must pass. Check returns its problems, or none. */
public interface ExposureBundleRule {
    List<String> check(ExposureBundle item);
}
