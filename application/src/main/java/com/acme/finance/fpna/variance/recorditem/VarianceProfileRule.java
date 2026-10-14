package com.acme.finance.fpna.variance.recorditem;

import java.util.List;

/** A rule a variance profile must pass. Check returns its problems, or none. */
public interface VarianceProfileRule {
    List<String> check(VarianceProfile item);
}
