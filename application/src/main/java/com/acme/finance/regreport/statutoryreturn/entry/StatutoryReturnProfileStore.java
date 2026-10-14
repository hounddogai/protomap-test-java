package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return profiles by code. */
public interface StatutoryReturnProfileStore {
    Optional<StatutoryReturnProfile> find(String code);

    void save(StatutoryReturnProfile item);

    boolean remove(String code);

    List<StatutoryReturnProfile> list();
}
