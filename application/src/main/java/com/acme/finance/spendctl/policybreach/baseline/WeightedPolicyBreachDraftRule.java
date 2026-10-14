package com.acme.finance.spendctl.policybreach.baseline;

import java.util.List;

/** A rule a weighted policy breach draft must pass. Check returns its problems, or none. */
public interface WeightedPolicyBreachDraftRule {
    List<String> check(WeightedPolicyBreachDraft item);
}
