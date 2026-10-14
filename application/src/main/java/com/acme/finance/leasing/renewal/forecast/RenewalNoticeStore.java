package com.acme.finance.leasing.renewal.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps renewal notices by code. */
public interface RenewalNoticeStore {
    Optional<RenewalNotice> find(String code);

    void save(RenewalNotice item);

    boolean remove(String code);

    List<RenewalNotice> list();
}
