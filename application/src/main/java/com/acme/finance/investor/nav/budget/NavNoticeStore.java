package com.acme.finance.investor.nav.budget;

import java.util.List;
import java.util.Optional;

/** Keeps nav notices by code. */
public interface NavNoticeStore {
    Optional<NavNotice> find(String code);

    void save(NavNotice item);

    boolean remove(String code);

    List<NavNotice> list();
}
