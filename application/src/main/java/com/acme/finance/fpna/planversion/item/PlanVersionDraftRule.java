package com.acme.finance.fpna.planversion.item;

import java.util.List;

/** A rule a plan version draft must pass. Check returns its problems, or none. */
public interface PlanVersionDraftRule {
    List<String> check(PlanVersionDraft item);
}
