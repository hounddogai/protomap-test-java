package com.acme.finance.spendctl.policybreach.draft;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach drafts by code. */
public interface PolicyBreachDraftStore {
    Optional<PolicyBreachDraft> find(String code);

    void save(PolicyBreachDraft item);

    boolean remove(String code);

    List<PolicyBreachDraft> list();
}
