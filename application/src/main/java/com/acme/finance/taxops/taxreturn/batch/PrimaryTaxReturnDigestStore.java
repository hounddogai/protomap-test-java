package com.acme.finance.taxops.taxreturn.batch;

import java.util.List;
import java.util.Optional;

/** Keeps primary tax return digests by code. */
public interface PrimaryTaxReturnDigestStore {
    Optional<PrimaryTaxReturnDigest> find(String code);

    void save(PrimaryTaxReturnDigest item);

    boolean remove(String code);

    List<PrimaryTaxReturnDigest> list();
}
