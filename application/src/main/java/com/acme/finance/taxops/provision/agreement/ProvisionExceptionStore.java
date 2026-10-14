package com.acme.finance.taxops.provision.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps provision exceptions by code. */
public interface ProvisionExceptionStore {
    Optional<ProvisionException> find(String code);

    void save(ProvisionException item);

    boolean remove(String code);

    List<ProvisionException> list();
}
