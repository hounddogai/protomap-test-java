package com.acme.finance.fpna.variance.variancegroup;

import java.util.List;

/** A rule a primary variance group must pass. Check returns its problems, or none. */
public interface PrimaryVarianceGroupRule {
    List<String> check(PrimaryVarianceGroup item);
}
