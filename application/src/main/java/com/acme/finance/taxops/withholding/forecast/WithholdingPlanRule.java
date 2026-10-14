package com.acme.finance.taxops.withholding.forecast;

import java.util.List;

/** A rule a withholding plan must pass. Check returns its problems, or none. */
public interface WithholdingPlanRule {
    List<String> check(WithholdingPlan item);
}
