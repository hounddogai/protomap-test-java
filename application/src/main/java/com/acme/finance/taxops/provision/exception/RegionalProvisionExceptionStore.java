package com.acme.finance.taxops.provision.exception;

import java.util.List;
import java.util.Optional;

/** Keeps regional provision exceptions by code. */
public interface RegionalProvisionExceptionStore {
    Optional<RegionalProvisionException> find(String code);

    void save(RegionalProvisionException item);

    boolean remove(String code);

    List<RegionalProvisionException> list();
}
