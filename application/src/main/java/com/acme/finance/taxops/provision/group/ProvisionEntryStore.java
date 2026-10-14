package com.acme.finance.taxops.provision.group;

import java.util.List;
import java.util.Optional;

/** Keeps provision entries by code. */
public interface ProvisionEntryStore {
    Optional<ProvisionEntry> find(String code);

    void save(ProvisionEntry item);

    boolean remove(String code);

    List<ProvisionEntry> list();
}
