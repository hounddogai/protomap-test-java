package com.acme.finance.regreport.template.item;

import java.util.List;
import java.util.Optional;

/** Keeps template manifests by code. */
public interface TemplateManifestStore {
    Optional<TemplateManifest> find(String code);

    void save(TemplateManifest item);

    boolean remove(String code);

    List<TemplateManifest> list();
}
