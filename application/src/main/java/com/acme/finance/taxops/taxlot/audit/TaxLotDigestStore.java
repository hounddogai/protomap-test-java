package com.acme.finance.taxops.taxlot.audit;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot digests by code. */
public interface TaxLotDigestStore {
    Optional<TaxLotDigest> find(String code);

    void save(TaxLotDigest item);

    boolean remove(String code);

    List<TaxLotDigest> list();
}
