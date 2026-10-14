package com.acme.finance.regreport.template.plan;

import java.util.List;
import java.util.Optional;

/** Keeps template plans by code. */
public interface TemplatePlanStore {
    Optional<TemplatePlan> find(String code);

    void save(TemplatePlan item);

    boolean remove(String code);

    List<TemplatePlan> list();
}
