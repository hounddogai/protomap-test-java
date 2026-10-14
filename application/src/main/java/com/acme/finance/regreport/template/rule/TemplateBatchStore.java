package com.acme.finance.regreport.template.rule;

import java.util.List;
import java.util.Optional;

/** Keeps template batches by code. */
public interface TemplateBatchStore {
    Optional<TemplateBatch> find(String code);

    void save(TemplateBatch item);

    boolean remove(String code);

    List<TemplateBatch> list();
}
