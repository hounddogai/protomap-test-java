package com.acme.finance.taxops.withholding.baseline;

import java.util.List;

/** A rule a withholding target must pass. Check returns its problems, or none. */
public interface WithholdingTargetRule {
    List<String> check(WithholdingTarget item);
}
