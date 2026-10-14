package com.acme.finance.regreport.filing.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps filing mappings by code. */
public interface FilingMappingStore {
    Optional<FilingMapping> find(String code);

    void save(FilingMapping item);

    boolean remove(String code);

    List<FilingMapping> list();
}
