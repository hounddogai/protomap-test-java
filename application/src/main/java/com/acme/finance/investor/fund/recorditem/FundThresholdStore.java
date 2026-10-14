package com.acme.finance.investor.fund.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps fund thresholds by code. */
public interface FundThresholdStore {
    Optional<FundThreshold> find(String code);

    void save(FundThreshold item);

    boolean remove(String code);

    List<FundThreshold> list();
}
