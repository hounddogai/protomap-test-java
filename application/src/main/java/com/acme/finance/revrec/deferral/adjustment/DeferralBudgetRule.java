package com.acme.finance.revrec.deferral.adjustment;

import java.util.List;

/** A rule a deferral budget must pass. Check returns its problems, or none. */
public interface DeferralBudgetRule {
    List<String> check(DeferralBudget item);
}
