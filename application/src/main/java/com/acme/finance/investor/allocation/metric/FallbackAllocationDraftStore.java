package com.acme.finance.investor.allocation.metric;

import java.util.List;
import java.util.Optional;

/** Keeps fallback allocation drafts by code. */
public interface FallbackAllocationDraftStore {
    Optional<FallbackAllocationDraft> find(String code);

    void save(FallbackAllocationDraft item);

    boolean remove(String code);

    List<FallbackAllocationDraft> list();
}
