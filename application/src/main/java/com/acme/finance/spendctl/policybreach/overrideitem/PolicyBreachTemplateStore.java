package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach templates by code. */
public interface PolicyBreachTemplateStore {
    Optional<PolicyBreachTemplate> find(String code);

    void save(PolicyBreachTemplate item);

    boolean remove(String code);

    List<PolicyBreachTemplate> list();
}
