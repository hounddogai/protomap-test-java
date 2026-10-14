package com.acme.finance.regreport.validation.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps validation mappings by code. */
public interface ValidationMappingStore {
    Optional<ValidationMapping> find(String code);

    void save(ValidationMapping item);

    boolean remove(String code);

    List<ValidationMapping> list();
}
