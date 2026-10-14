package com.acme.finance.regreport.statutoryreturn.returnestimate;

import java.util.List;
import java.util.Optional;

/** Keeps rolling statutory return estimates by code. */
public interface RollingStatutoryReturnEstimateStore {
    Optional<RollingStatutoryReturnEstimate> find(String code);

    void save(RollingStatutoryReturnEstimate item);

    boolean remove(String code);

    List<RollingStatutoryReturnEstimate> list();
}
