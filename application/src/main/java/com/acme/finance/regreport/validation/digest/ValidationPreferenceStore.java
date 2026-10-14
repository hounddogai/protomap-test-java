package com.acme.finance.regreport.validation.digest;

import java.util.List;
import java.util.Optional;

/** Keeps validation preferences by code. */
public interface ValidationPreferenceStore {
    Optional<ValidationPreference> find(String code);

    void save(ValidationPreference item);

    boolean remove(String code);

    List<ValidationPreference> list();
}
