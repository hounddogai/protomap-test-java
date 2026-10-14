package com.acme.finance.regreport.template.profile;

import java.util.List;
import java.util.Optional;

/** Keeps template rollups by code. */
public interface TemplateRollupStore {
    Optional<TemplateRollup> find(String code);

    void save(TemplateRollup item);

    boolean remove(String code);

    List<TemplateRollup> list();
}
