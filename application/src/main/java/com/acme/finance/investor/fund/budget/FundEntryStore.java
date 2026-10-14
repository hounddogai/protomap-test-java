package com.acme.finance.investor.fund.budget;

import java.util.List;
import java.util.Optional;

/** Keeps fund entries by code. */
public interface FundEntryStore {
    Optional<FundEntry> find(String code);

    void save(FundEntry item);

    boolean remove(String code);

    List<FundEntry> list();
}
