package com.acme.finance.investor.capitalcall.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps capital call windows by code. */
public interface CapitalCallWindowStore {
    Optional<CapitalCallWindow> find(String code);

    void save(CapitalCallWindow item);

    boolean remove(String code);

    List<CapitalCallWindow> list();
}
