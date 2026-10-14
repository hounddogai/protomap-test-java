package com.acme.finance.investor.capitalcall.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps strict capital call mappings by code. */
public interface StrictCapitalCallMappingStore {
    Optional<StrictCapitalCallMapping> find(String code);

    void save(StrictCapitalCallMapping item);

    boolean remove(String code);

    List<StrictCapitalCallMapping> list();
}
