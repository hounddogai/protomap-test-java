package com.acme.finance.regreport.validation.validationtemplate;

import java.util.List;
import java.util.Optional;

/** Keeps weighted validation templates by code. */
public interface WeightedValidationTemplateStore {
    Optional<WeightedValidationTemplate> find(String code);

    void save(WeightedValidationTemplate item);

    boolean remove(String code);

    List<WeightedValidationTemplate> list();
}
