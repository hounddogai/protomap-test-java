package com.acme.finance.fpna.variance.variancedraft;

import java.util.List;
import java.util.Optional;

/** Keeps fallback variance drafts by code. */
public interface FallbackVarianceDraftStore {
    Optional<FallbackVarianceDraft> find(String code);

    void save(FallbackVarianceDraft item);

    boolean remove(String code);

    List<FallbackVarianceDraft> list();
}
