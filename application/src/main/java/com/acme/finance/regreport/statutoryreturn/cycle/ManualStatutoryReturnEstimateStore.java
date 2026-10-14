package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps manual statutory return estimates by code. */
public interface ManualStatutoryReturnEstimateStore {
    Optional<ManualStatutoryReturnEstimate> find(String code);

    void save(ManualStatutoryReturnEstimate item);

    boolean remove(String code);

    List<ManualStatutoryReturnEstimate> list();
}
