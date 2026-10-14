package com.acme.finance.fpna.variance.group;

import java.util.List;

/** A rule a variance exception must pass. Check returns its problems, or none. */
public interface VarianceExceptionRule {
    List<String> check(VarianceException item);
}
