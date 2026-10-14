package com.acme.finance.regreport.validation.validationtemplate;

import java.util.List;
import java.util.Optional;

/** Keeps weighted validation plans by code. */
public interface WeightedValidationPlanStore {
    Optional<WeightedValidationPlan> find(String code);

    void save(WeightedValidationPlan item);

    boolean remove(String code);

    List<WeightedValidationPlan> list();
}
