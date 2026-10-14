package com.acme.finance.credit.exposure.variance;

import java.util.List;

/** A rule a capped exposure record must pass. Check returns its problems, or none. */
public interface CappedExposureRecordRule {
    List<String> check(CappedExposureRecord item);
}
