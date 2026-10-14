package com.acme.finance.regreport.template.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps fallback template manifests by code. */
public interface FallbackTemplateManifestStore {
    Optional<FallbackTemplateManifest> find(String code);

    void save(FallbackTemplateManifest item);

    boolean remove(String code);

    List<FallbackTemplateManifest> list();
}
