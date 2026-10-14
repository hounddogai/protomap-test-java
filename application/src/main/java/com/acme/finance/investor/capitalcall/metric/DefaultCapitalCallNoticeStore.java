package com.acme.finance.investor.capitalcall.metric;

import java.util.List;
import java.util.Optional;

/** Keeps default capital call notices by code. */
public interface DefaultCapitalCallNoticeStore {
    Optional<DefaultCapitalCallNotice> find(String code);

    void save(DefaultCapitalCallNotice item);

    boolean remove(String code);

    List<DefaultCapitalCallNotice> list();
}
