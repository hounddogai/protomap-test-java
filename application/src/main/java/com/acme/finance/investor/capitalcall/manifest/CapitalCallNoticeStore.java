package com.acme.finance.investor.capitalcall.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps capital call notices by code. */
public interface CapitalCallNoticeStore {
    Optional<CapitalCallNotice> find(String code);

    void save(CapitalCallNotice item);

    boolean remove(String code);

    List<CapitalCallNotice> list();
}
