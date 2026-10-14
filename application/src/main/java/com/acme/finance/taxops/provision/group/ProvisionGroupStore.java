package com.acme.finance.taxops.provision.group;

import java.util.List;
import java.util.Optional;

/** Keeps provision groups by code. */
public interface ProvisionGroupStore {
    Optional<ProvisionGroup> find(String code);

    void save(ProvisionGroup item);

    boolean remove(String code);

    List<ProvisionGroup> list();
}
