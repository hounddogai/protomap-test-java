package com.acme.finance.regreport.statutoryreturn.group;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return targets by code. */
public interface StatutoryReturnTargetStore {
    Optional<StatutoryReturnTarget> find(String code);

    void save(StatutoryReturnTarget item);

    boolean remove(String code);

    List<StatutoryReturnTarget> list();
}
