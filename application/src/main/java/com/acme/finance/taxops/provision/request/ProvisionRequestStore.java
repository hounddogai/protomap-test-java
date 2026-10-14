package com.acme.finance.taxops.provision.request;

import java.util.List;
import java.util.Optional;

/** Keeps provision requests by code. */
public interface ProvisionRequestStore {
    Optional<ProvisionRequest> find(String code);

    void save(ProvisionRequest item);

    boolean remove(String code);

    List<ProvisionRequest> list();
}
