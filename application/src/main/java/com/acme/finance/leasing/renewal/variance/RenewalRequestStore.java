package com.acme.finance.leasing.renewal.variance;

import java.util.List;
import java.util.Optional;

/** Keeps renewal requests by code. */
public interface RenewalRequestStore {
    Optional<RenewalRequest> find(String code);

    void save(RenewalRequest item);

    boolean remove(String code);

    List<RenewalRequest> list();
}
