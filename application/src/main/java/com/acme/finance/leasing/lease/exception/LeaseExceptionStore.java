package com.acme.finance.leasing.lease.exception;

import java.util.List;
import java.util.Optional;

/** Keeps lease exceptions by code. */
public interface LeaseExceptionStore {
    Optional<LeaseException> find(String code);

    void save(LeaseException item);

    boolean remove(String code);

    List<LeaseException> list();
}
