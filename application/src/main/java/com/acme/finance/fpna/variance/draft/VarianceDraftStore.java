package com.acme.finance.fpna.variance.draft;

import java.util.List;
import java.util.Optional;

/** Keeps variance drafts by code. */
public interface VarianceDraftStore {
    Optional<VarianceDraft> find(String code);

    void save(VarianceDraft item);

    boolean remove(String code);

    List<VarianceDraft> list();
}
