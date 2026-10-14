package com.acme.finance.cashmgmt.cashposition.digest;

import java.util.List;
import java.util.Optional;

/** Keeps cash position digests by code. */
public interface CashPositionDigestStore {
    Optional<CashPositionDigest> find(String code);

    void save(CashPositionDigest item);

    boolean remove(String code);

    List<CashPositionDigest> list();
}
