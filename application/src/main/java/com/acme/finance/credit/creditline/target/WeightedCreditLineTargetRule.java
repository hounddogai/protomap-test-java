package com.acme.finance.credit.creditline.target;

import java.util.List;

/** A rule a weighted credit line target must pass. Check returns its problems, or none. */
public interface WeightedCreditLineTargetRule {
    List<String> check(WeightedCreditLineTarget item);
}
