package com.acme.finance.leasing.rightofuse.draft;

import java.util.List;
import java.util.Optional;

/** Keeps batched right of use drafts by code. */
public interface BatchedRightOfUseDraftStore {
    Optional<BatchedRightOfUseDraft> find(String code);

    void save(BatchedRightOfUseDraft item);

    boolean remove(String code);

    List<BatchedRightOfUseDraft> list();
}
