package com.acme.finance.leasing.renewal.exception;

import java.util.List;
import java.util.Optional;

/** Keeps lenient renewal profiles by code. */
public interface LenientRenewalProfileStore {
    Optional<LenientRenewalProfile> find(String code);

    void save(LenientRenewalProfile item);

    boolean remove(String code);

    List<LenientRenewalProfile> list();
}
