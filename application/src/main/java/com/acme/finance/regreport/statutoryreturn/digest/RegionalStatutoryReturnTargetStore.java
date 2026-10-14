package com.acme.finance.regreport.statutoryreturn.digest;

import java.util.List;
import java.util.Optional;

/** Keeps regional statutory return targets by code. */
public interface RegionalStatutoryReturnTargetStore {
    Optional<RegionalStatutoryReturnTarget> find(String code);

    void save(RegionalStatutoryReturnTarget item);

    boolean remove(String code);

    List<RegionalStatutoryReturnTarget> list();
}
