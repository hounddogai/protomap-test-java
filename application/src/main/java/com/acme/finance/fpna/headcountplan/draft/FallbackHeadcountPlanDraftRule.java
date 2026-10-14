package com.acme.finance.fpna.headcountplan.draft;

import java.util.List;

/** A rule a fallback headcount plan draft must pass. Check returns its problems, or none. */
public interface FallbackHeadcountPlanDraftRule {
    List<String> check(FallbackHeadcountPlanDraft item);
}
