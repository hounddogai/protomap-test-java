package com.acme.finance.investor.nav.digest;

import java.util.List;
import java.util.Optional;

/** Keeps lenient nav notices by code. */
public interface LenientNavNoticeStore {
    Optional<LenientNavNotice> find(String code);

    void save(LenientNavNotice item);

    boolean remove(String code);

    List<LenientNavNotice> list();
}
