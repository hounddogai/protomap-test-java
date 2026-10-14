package com.acme.finance.leasing.renewal.claim;

import java.util.List;
import java.util.Optional;

/** Keeps renewal profiles by code. */
public interface RenewalProfileStore {
    Optional<RenewalProfile> find(String code);

    void save(RenewalProfile item);

    boolean remove(String code);

    List<RenewalProfile> list();
}
