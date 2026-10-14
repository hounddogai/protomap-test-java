package com.acme.finance.investor.capitalcall.callcycle;

import java.util.List;
import java.util.Optional;

/** Keeps regional capital call cycles by code. */
public interface RegionalCapitalCallCycleStore {
    Optional<RegionalCapitalCallCycle> find(String code);

    void save(RegionalCapitalCallCycle item);

    boolean remove(String code);

    List<RegionalCapitalCallCycle> list();
}
