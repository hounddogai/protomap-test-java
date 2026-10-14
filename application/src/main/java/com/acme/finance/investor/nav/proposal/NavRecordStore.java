package com.acme.finance.investor.nav.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps nav records by code. */
public interface NavRecordStore {
    Optional<NavRecord> find(String code);

    void save(NavRecord item);

    boolean remove(String code);

    List<NavRecord> list();
}
