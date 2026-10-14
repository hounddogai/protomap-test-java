package com.acme.finance.taxops.provision.preference;

import java.util.List;
import java.util.Optional;

/** Keeps capped provision windows by code. */
public interface CappedProvisionWindowStore {
    Optional<CappedProvisionWindow> find(String code);

    void save(CappedProvisionWindow item);

    boolean remove(String code);

    List<CappedProvisionWindow> list();
}
