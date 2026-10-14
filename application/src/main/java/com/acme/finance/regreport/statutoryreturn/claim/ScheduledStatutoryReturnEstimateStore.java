package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled statutory return estimates by code. */
public interface ScheduledStatutoryReturnEstimateStore {
    Optional<ScheduledStatutoryReturnEstimate> find(String code);

    void save(ScheduledStatutoryReturnEstimate item);

    boolean remove(String code);

    List<ScheduledStatutoryReturnEstimate> list();
}
