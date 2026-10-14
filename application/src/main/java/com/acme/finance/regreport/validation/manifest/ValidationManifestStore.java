package com.acme.finance.regreport.validation.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps validation manifests by code. */
public interface ValidationManifestStore {
    Optional<ValidationManifest> find(String code);

    void save(ValidationManifest item);

    boolean remove(String code);

    List<ValidationManifest> list();
}
