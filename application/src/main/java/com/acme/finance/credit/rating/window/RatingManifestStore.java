package com.acme.finance.credit.rating.window;

import java.util.List;
import java.util.Optional;

/** Keeps rating manifests by code. */
public interface RatingManifestStore {
    Optional<RatingManifest> find(String code);

    void save(RatingManifest item);

    boolean remove(String code);

    List<RatingManifest> list();
}
