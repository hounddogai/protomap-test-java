package com.acme.finance.leasing.lease.exception;

import java.util.List;
import java.util.Optional;

/** Keeps manual lease exceptions by code. */
public interface ManualLeaseExceptionStore {
    Optional<ManualLeaseException> find(String code);

    void save(ManualLeaseException item);

    boolean remove(String code);

    List<ManualLeaseException> list();
}
