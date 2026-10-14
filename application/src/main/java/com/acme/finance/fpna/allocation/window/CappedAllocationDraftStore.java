package com.acme.finance.fpna.allocation.window;

import java.util.List;
import java.util.Optional;

/** Keeps capped allocation drafts by code. */
public interface CappedAllocationDraftStore {
    Optional<CappedAllocationDraft> find(String code);

    void save(CappedAllocationDraft item);

    boolean remove(String code);

    List<CappedAllocationDraft> list();
}
