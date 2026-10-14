package com.acme.finance.regreport.template.summary;

import java.util.List;
import java.util.Optional;

/** Keeps template overrides by code. */
public interface TemplateOverrideStore {
    Optional<TemplateOverride> find(String code);

    void save(TemplateOverride item);

    boolean remove(String code);

    List<TemplateOverride> list();
}
