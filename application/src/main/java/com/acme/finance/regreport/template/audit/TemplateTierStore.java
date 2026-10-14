package com.acme.finance.regreport.template.audit;

import java.util.List;
import java.util.Optional;

/** Keeps template tiers by code. */
public interface TemplateTierStore {
    Optional<TemplateTier> find(String code);

    void save(TemplateTier item);

    boolean remove(String code);

    List<TemplateTier> list();
}
