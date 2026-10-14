package com.acme.finance.regreport.template.rule;

import java.util.List;
import java.util.Optional;

/** Keeps template rules by code. */
public interface TemplateRuleStore {
    Optional<TemplateRule> find(String code);

    void save(TemplateRule item);

    boolean remove(String code);

    List<TemplateRule> list();
}
