package com.acme.finance.investor.capitalcall.window;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive capital call windows by code. */
public interface AdaptiveCapitalCallWindowStore {
    Optional<AdaptiveCapitalCallWindow> find(String code);

    void save(AdaptiveCapitalCallWindow item);

    boolean remove(String code);

    List<AdaptiveCapitalCallWindow> list();
}
