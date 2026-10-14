package com.acme.finance.taxops.provision.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps provision windows by code. */
public interface ProvisionWindowStore {
    Optional<ProvisionWindow> find(String code);

    void save(ProvisionWindow item);

    boolean remove(String code);

    List<ProvisionWindow> list();
}
