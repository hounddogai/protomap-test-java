package com.acme.finance.credit.exposure.segment;

import java.util.List;

/** A rule a batched exposure bundle must pass. Check returns its problems, or none. */
public interface BatchedExposureBundleRule {
    List<String> check(BatchedExposureBundle item);
}
