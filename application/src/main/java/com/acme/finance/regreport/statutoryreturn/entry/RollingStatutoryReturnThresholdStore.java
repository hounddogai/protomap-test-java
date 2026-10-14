package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.List;
import java.util.Optional;

/** Keeps rolling statutory return thresholds by code. */
public interface RollingStatutoryReturnThresholdStore {
    Optional<RollingStatutoryReturnThreshold> find(String code);

    void save(RollingStatutoryReturnThreshold item);

    boolean remove(String code);

    List<RollingStatutoryReturnThreshold> list();
}
