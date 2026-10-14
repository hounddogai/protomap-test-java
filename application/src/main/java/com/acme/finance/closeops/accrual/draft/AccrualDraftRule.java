package com.acme.finance.closeops.accrual.draft;

import java.util.List;

/** A rule a accrual draft must pass. Check returns its problems, or none. */
public interface AccrualDraftRule {
    List<String> check(AccrualDraft item);
}
