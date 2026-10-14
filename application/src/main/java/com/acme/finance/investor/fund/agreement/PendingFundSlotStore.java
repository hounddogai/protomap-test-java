package com.acme.finance.investor.fund.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps pending fund slots by code. */
public interface PendingFundSlotStore {
    Optional<PendingFundSlot> find(String code);

    void save(PendingFundSlot item);

    boolean remove(String code);

    List<PendingFundSlot> list();
}
