package com.acme.finance.closeops.elimination.segment;

import java.util.List;
import java.util.Optional;

/** Keeps elimination templates by code. */
public interface EliminationTemplateStore {
    Optional<EliminationTemplate> find(String code);

    void save(EliminationTemplate item);

    boolean remove(String code);

    List<EliminationTemplate> list();
}
