package com.acme.finance.revrec.deferral.notice;

import java.util.List;
import java.util.Optional;

/** Keeps deferral notices by code. */
public interface DeferralNoticeStore {
    Optional<DeferralNotice> find(String code);

    void save(DeferralNotice item);

    boolean remove(String code);

    List<DeferralNotice> list();
}
