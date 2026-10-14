package com.acme.finance.taxops.provision.provisionexception;

import java.util.List;
import java.util.Optional;

/** Keeps capped provision exceptions by code. */
public interface CappedProvisionExceptionStore {
    Optional<CappedProvisionException> find(String code);

    void save(CappedProvisionException item);

    boolean remove(String code);

    List<CappedProvisionException> list();
}
