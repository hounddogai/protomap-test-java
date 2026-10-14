package com.acme.finance.cashmgmt.cashposition.positiondraft;

import java.util.List;

/** A rule a global cash position draft must pass. Check returns its problems, or none. */
public interface GlobalCashPositionDraftRule {
    List<String> check(GlobalCashPositionDraft item);
}
