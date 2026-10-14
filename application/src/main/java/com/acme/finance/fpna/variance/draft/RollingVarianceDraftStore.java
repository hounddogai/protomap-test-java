package com.acme.finance.fpna.variance.draft;

import java.util.List;
import java.util.Optional;

/** Keeps rolling variance drafts by code. */
public interface RollingVarianceDraftStore {
    Optional<RollingVarianceDraft> find(String code);

    void save(RollingVarianceDraft item);

    boolean remove(String code);

    List<RollingVarianceDraft> list();
}
