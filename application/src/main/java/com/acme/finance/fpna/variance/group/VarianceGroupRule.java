package com.acme.finance.fpna.variance.group;

import java.util.List;

/** A rule a variance group must pass. Check returns its problems, or none. */
public interface VarianceGroupRule {
    List<String> check(VarianceGroup item);
}
