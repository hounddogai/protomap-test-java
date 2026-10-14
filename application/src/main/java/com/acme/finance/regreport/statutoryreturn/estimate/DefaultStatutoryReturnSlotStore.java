package com.acme.finance.regreport.statutoryreturn.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps default statutory return slots by code. */
public interface DefaultStatutoryReturnSlotStore {
    Optional<DefaultStatutoryReturnSlot> find(String code);

    void save(DefaultStatutoryReturnSlot item);

    boolean remove(String code);

    List<DefaultStatutoryReturnSlot> list();
}
