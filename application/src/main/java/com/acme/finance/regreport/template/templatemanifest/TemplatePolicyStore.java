package com.acme.finance.regreport.template.templatemanifest;

import java.util.List;
import java.util.Optional;

/** Keeps template policies by code. */
public interface TemplatePolicyStore {
    Optional<TemplatePolicy> find(String code);

    void save(TemplatePolicy item);

    boolean remove(String code);

    List<TemplatePolicy> list();
}
