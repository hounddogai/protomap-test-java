package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return mappings by code. */
public interface StatutoryReturnMappingStore {
    Optional<StatutoryReturnMapping> find(String code);

    void save(StatutoryReturnMapping item);

    boolean remove(String code);

    List<StatutoryReturnMapping> list();
}
