package com.acme.finance.fpna.variance.recorditem;

import java.util.List;

/** A rule a variance record must pass. Check returns its problems, or none. */
public interface VarianceRecordRule {
    List<String> check(VarianceRecord item);
}
