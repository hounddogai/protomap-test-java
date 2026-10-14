package com.acme.finance.investor.fund.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps global fund slots by code. */
public interface GlobalFundSlotStore {
    Optional<GlobalFundSlot> find(String code);

    void save(GlobalFundSlot item);

    boolean remove(String code);

    List<GlobalFundSlot> list();
}
