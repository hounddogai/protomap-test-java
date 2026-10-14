package com.acme.finance.regreport.validation.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps validation entries by code. */
public interface ValidationEntryStore {
    Optional<ValidationEntry> find(String code);

    void save(ValidationEntry item);

    boolean remove(String code);

    List<ValidationEntry> list();
}
