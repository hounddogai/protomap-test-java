package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps strict statutory return thresholds by code. */
public interface StrictStatutoryReturnThresholdStore {
    Optional<StrictStatutoryReturnThreshold> find(String code);

    void save(StrictStatutoryReturnThreshold item);

    boolean remove(String code);

    List<StrictStatutoryReturnThreshold> list();
}
