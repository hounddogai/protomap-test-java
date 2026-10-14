package com.acme.finance.closeops.accrual.score;

import java.util.List;

/** A rule a strict accrual draft must pass. Check returns its problems, or none. */
public interface StrictAccrualDraftRule {
    List<String> check(StrictAccrualDraft item);
}
