package com.acme.finance.revrec.deferral.slot;

import java.util.List;
import java.util.Optional;

/** Keeps deferral slots by code. */
public interface DeferralSlotStore {
    Optional<DeferralSlot> find(String code);

    void save(DeferralSlot item);

    boolean remove(String code);

    List<DeferralSlot> list();
}
