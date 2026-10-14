package com.acme.finance.regreport.statutoryreturn.group;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return groups by code. */
public interface StatutoryReturnGroupStore {
    Optional<StatutoryReturnGroup> find(String code);

    void save(StatutoryReturnGroup item);

    boolean remove(String code);

    List<StatutoryReturnGroup> list();
}
