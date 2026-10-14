package com.acme.finance.fpna.planversion.adjustment;

import java.util.List;

/** A rule a plan version agreement must pass. Check returns its problems, or none. */
public interface PlanVersionAgreementRule {
    List<String> check(PlanVersionAgreement item);
}
