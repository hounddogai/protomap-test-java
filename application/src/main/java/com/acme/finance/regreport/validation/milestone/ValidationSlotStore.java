package com.acme.finance.regreport.validation.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps validation slots by code. */
public interface ValidationSlotStore {
    Optional<ValidationSlot> find(String code);

    void save(ValidationSlot item);

    boolean remove(String code);

    List<ValidationSlot> list();
}
