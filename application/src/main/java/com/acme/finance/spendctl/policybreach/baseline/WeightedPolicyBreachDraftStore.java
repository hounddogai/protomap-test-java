package com.acme.finance.spendctl.policybreach.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps weighted policy breach drafts by code. */
public interface WeightedPolicyBreachDraftStore {
    Optional<WeightedPolicyBreachDraft> find(String code);

    void save(WeightedPolicyBreachDraft item);

    boolean remove(String code);

    List<WeightedPolicyBreachDraft> list();
}
