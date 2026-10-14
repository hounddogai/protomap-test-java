package com.acme.finance.credit.rating.exception;

import java.util.List;
import java.util.Optional;

/** Keeps strict rating manifests by code. */
public interface StrictRatingManifestStore {
    Optional<StrictRatingManifest> find(String code);

    void save(StrictRatingManifest item);

    boolean remove(String code);

    List<StrictRatingManifest> list();
}
