package com.acme.finance.fpna.planversion.item;

import java.util.List;

/** A rule a legacy plan version draft must pass. Check returns its problems, or none. */
public interface LegacyPlanVersionDraftRule {
    List<String> check(LegacyPlanVersionDraft item);
}
