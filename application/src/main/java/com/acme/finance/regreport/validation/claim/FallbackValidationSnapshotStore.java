package com.acme.finance.regreport.validation.claim;

import java.util.List;
import java.util.Optional;

/** Keeps fallback validation snapshots by code. */
public interface FallbackValidationSnapshotStore {
    Optional<FallbackValidationSnapshot> find(String code);

    void save(FallbackValidationSnapshot item);

    boolean remove(String code);

    List<FallbackValidationSnapshot> list();
}
