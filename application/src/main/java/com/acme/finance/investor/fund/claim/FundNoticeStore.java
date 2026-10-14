package com.acme.finance.investor.fund.claim;

import java.util.List;
import java.util.Optional;

/** Keeps fund notices by code. */
public interface FundNoticeStore {
    Optional<FundNotice> find(String code);

    void save(FundNotice item);

    boolean remove(String code);

    List<FundNotice> list();
}
