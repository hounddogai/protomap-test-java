package com.acme.finance.taxops.withholding.schedule;

import java.util.List;

/** A rule a withholding policy must pass. Check returns its problems, or none. */
public interface WithholdingPolicyRule {
    List<String> check(WithholdingPolicy item);
}
