package com.acme.finance.regreport.validation.budget;

import java.util.List;
import java.util.Optional;

/** Keeps manual validation slots by code. */
public interface ManualValidationSlotStore {
    Optional<ManualValidationSlot> find(String code);

    void save(ManualValidationSlot item);

    boolean remove(String code);

    List<ManualValidationSlot> list();
}
