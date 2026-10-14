package com.acme.finance.investor.allocation.profile;

import java.util.List;
import java.util.Optional;

/** Keeps allocation drafts by code. */
public interface AllocationDraftStore {
    Optional<AllocationDraft> find(String code);

    void save(AllocationDraft item);

    boolean remove(String code);

    List<AllocationDraft> list();
}
