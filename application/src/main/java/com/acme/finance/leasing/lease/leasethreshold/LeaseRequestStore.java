package com.acme.finance.leasing.lease.leasethreshold;

import java.util.List;
import java.util.Optional;

/** Keeps lease requests by code. */
public interface LeaseRequestStore {
    Optional<LeaseRequest> find(String code);

    void save(LeaseRequest item);

    boolean remove(String code);

    List<LeaseRequest> list();
}
