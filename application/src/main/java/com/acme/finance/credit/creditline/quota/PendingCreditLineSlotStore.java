package com.acme.finance.credit.creditline.quota;

import java.util.List;
import java.util.Optional;

/** Keeps pending credit line slots by code. */
public interface PendingCreditLineSlotStore {
    Optional<PendingCreditLineSlot> find(String code);

    void save(PendingCreditLineSlot item);

    boolean remove(String code);

    List<PendingCreditLineSlot> list();
}
