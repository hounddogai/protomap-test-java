package com.acme.finance.investor.fund.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps fund slots by code. */
public interface FundSlotStore {
    Optional<FundSlot> find(String code);

    void save(FundSlot item);

    boolean remove(String code);

    List<FundSlot> list();
}
