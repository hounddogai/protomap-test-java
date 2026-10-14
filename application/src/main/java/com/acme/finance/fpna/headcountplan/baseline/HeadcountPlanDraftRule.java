package com.acme.finance.fpna.headcountplan.baseline;

import java.util.List;

/** A rule a headcount plan draft must pass. Check returns its problems, or none. */
public interface HeadcountPlanDraftRule {
    List<String> check(HeadcountPlanDraft item);
}
