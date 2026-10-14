package com.acme.finance.regreport.filing.profile;

import java.util.List;
import java.util.Optional;

/** Keeps filing overrides by code. */
public interface FilingOverrideStore {
    Optional<FilingOverride> find(String code);

    void save(FilingOverride item);

    boolean remove(String code);

    List<FilingOverride> list();
}
