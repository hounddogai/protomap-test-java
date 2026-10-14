package com.acme.finance.regreport.validation.profile;

import java.util.List;
import java.util.Optional;

/** Keeps validation profiles by code. */
public interface ValidationProfileStore {
    Optional<ValidationProfile> find(String code);

    void save(ValidationProfile item);

    boolean remove(String code);

    List<ValidationProfile> list();
}
