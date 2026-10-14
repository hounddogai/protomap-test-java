package com.acme.finance.investor.distribution.review;

import java.util.List;
import java.util.Optional;

/** Keeps distribution ledgers by code. */
public interface DistributionLedgerStore {
    Optional<DistributionLedger> find(String code);

    void save(DistributionLedger item);

    boolean remove(String code);

    List<DistributionLedger> list();
}
