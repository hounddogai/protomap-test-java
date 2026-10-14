package com.acme.finance.investor.fund.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps fund records by code. */
public interface FundRecordStore {
    Optional<FundRecord> find(String code);

    void save(FundRecord item);

    boolean remove(String code);

    List<FundRecord> list();
}
