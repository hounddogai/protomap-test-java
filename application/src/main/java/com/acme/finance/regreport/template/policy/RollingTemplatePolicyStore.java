package com.acme.finance.regreport.template.policy;

import java.util.List;
import java.util.Optional;

/** Keeps rolling template policies by code. */
public interface RollingTemplatePolicyStore {
    Optional<RollingTemplatePolicy> find(String code);

    void save(RollingTemplatePolicy item);

    boolean remove(String code);

    List<RollingTemplatePolicy> list();
}
