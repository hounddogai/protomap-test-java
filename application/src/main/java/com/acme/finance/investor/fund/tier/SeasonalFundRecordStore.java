package com.acme.finance.investor.fund.tier;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal fund records by code. */
public interface SeasonalFundRecordStore {
    Optional<SeasonalFundRecord> find(String code);

    void save(SeasonalFundRecord item);

    boolean remove(String code);

    List<SeasonalFundRecord> list();
}
