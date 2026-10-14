package com.acme.finance.credit.covenant.audit;

import java.util.List;
import java.util.Optional;

/** Keeps covenant drafts by code. */
public interface CovenantDraftStore {
    Optional<CovenantDraft> find(String code);

    void save(CovenantDraft item);

    boolean remove(String code);

    List<CovenantDraft> list();
}
