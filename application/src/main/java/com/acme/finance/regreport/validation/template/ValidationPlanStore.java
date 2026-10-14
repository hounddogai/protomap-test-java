package com.acme.finance.regreport.validation.template;

import java.util.List;
import java.util.Optional;

/** Keeps validation plans by code. */
public interface ValidationPlanStore {
    Optional<ValidationPlan> find(String code);

    void save(ValidationPlan item);

    boolean remove(String code);

    List<ValidationPlan> list();
}
