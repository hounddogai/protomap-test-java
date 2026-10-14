package com.acme.finance.regreport.template.plan;

import java.util.List;
import java.util.Optional;

/** Keeps template digests by code. */
public interface TemplateDigestStore {
    Optional<TemplateDigest> find(String code);

    void save(TemplateDigest item);

    boolean remove(String code);

    List<TemplateDigest> list();
}
