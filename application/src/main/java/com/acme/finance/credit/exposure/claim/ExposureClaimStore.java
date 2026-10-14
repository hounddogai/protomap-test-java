package com.acme.finance.credit.exposure.claim;

import java.util.List;
import java.util.Optional;

/** Keeps exposure claims by code. */
public interface ExposureClaimStore {
    Optional<ExposureClaim> find(String code);

    void save(ExposureClaim item);

    boolean remove(String code);

    List<ExposureClaim> list();
}
