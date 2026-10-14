package com.acme.finance.regreport.template.templateaudit;

import java.util.List;
import java.util.Optional;

/** Keeps template cycles by code. */
public interface TemplateCycleStore {
    Optional<TemplateCycle> find(String code);

    void save(TemplateCycle item);

    boolean remove(String code);

    List<TemplateCycle> list();
}
