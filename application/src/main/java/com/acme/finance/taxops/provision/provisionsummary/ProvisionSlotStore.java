package com.acme.finance.taxops.provision.provisionsummary;

import java.util.List;
import java.util.Optional;

/** Keeps provision slots by code. */
public interface ProvisionSlotStore {
    Optional<ProvisionSlot> find(String code);

    void save(ProvisionSlot item);

    boolean remove(String code);

    List<ProvisionSlot> list();
}
