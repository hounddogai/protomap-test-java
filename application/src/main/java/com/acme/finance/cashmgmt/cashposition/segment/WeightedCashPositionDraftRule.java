package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.List;

/** A rule a weighted cash position draft must pass. Check returns its problems, or none. */
public interface WeightedCashPositionDraftRule {
    List<String> check(WeightedCashPositionDraft item);
}
