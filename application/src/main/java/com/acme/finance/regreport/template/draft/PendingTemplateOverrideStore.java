package com.acme.finance.regreport.template.draft;

import java.util.List;
import java.util.Optional;

/** Keeps pending template overrides by code. */
public interface PendingTemplateOverrideStore {
    Optional<PendingTemplateOverride> find(String code);

    void save(PendingTemplateOverride item);

    boolean remove(String code);

    List<PendingTemplateOverride> list();
}
