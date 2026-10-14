package com.acme.finance.regreport.validation.validationmapping;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled validation mappings by code. */
public interface ScheduledValidationMappingStore {
    Optional<ScheduledValidationMapping> find(String code);

    void save(ScheduledValidationMapping item);

    boolean remove(String code);

    List<ScheduledValidationMapping> list();
}
