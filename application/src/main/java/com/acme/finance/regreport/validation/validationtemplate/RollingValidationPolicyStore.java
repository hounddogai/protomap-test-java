package com.acme.finance.regreport.validation.validationtemplate;

import java.util.List;
import java.util.Optional;

/** Keeps rolling validation policies by code. */
public interface RollingValidationPolicyStore {
    Optional<RollingValidationPolicy> find(String code);

    void save(RollingValidationPolicy item);

    boolean remove(String code);

    List<RollingValidationPolicy> list();
}
