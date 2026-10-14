package com.acme.finance.spendctl.policybreach.draft;

import java.util.List;

/** A rule a policy breach draft must pass. Check returns its problems, or none. */
public interface PolicyBreachDraftRule {
    List<String> check(PolicyBreachDraft item);
}
