package com.acme.finance.regreport.validation.quota;

import java.util.List;
import java.util.Optional;

/** Keeps validation bundles by code. */
public interface ValidationBundleStore {
    Optional<ValidationBundle> find(String code);

    void save(ValidationBundle item);

    boolean remove(String code);

    List<ValidationBundle> list();
}
