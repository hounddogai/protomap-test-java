package com.acme.finance.taxops.withholding.adjustment;

import java.util.List;

/** A rule a lenient withholding plan must pass. Check returns its problems, or none. */
public interface LenientWithholdingPlanRule {
    List<String> check(LenientWithholdingPlan item);
}
