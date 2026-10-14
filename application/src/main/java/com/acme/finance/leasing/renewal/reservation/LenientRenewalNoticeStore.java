package com.acme.finance.leasing.renewal.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps lenient renewal notices by code. */
public interface LenientRenewalNoticeStore {
    Optional<LenientRenewalNotice> find(String code);

    void save(LenientRenewalNotice item);

    boolean remove(String code);

    List<LenientRenewalNotice> list();
}
