package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return requests by code. */
public interface StatutoryReturnRequestStore {
    Optional<StatutoryReturnRequest> find(String code);

    void save(StatutoryReturnRequest item);

    boolean remove(String code);

    List<StatutoryReturnRequest> list();
}
