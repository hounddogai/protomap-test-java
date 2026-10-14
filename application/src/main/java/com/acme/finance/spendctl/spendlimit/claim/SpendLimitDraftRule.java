package com.acme.finance.spendctl.spendlimit.claim;

import java.util.List;

/** A rule a spend limit draft must pass. Check returns its problems, or none. */
public interface SpendLimitDraftRule {
    List<String> check(SpendLimitDraft item);
}
