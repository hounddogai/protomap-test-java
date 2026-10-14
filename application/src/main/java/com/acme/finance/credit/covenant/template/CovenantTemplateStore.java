package com.acme.finance.credit.covenant.template;

import java.util.List;
import java.util.Optional;

/** Keeps covenant templates by code. */
public interface CovenantTemplateStore {
    Optional<CovenantTemplate> find(String code);

    void save(CovenantTemplate item);

    boolean remove(String code);

    List<CovenantTemplate> list();
}
