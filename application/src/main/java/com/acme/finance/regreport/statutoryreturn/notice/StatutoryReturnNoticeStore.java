package com.acme.finance.regreport.statutoryreturn.notice;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return notices by code. */
public interface StatutoryReturnNoticeStore {
    Optional<StatutoryReturnNotice> find(String code);

    void save(StatutoryReturnNotice item);

    boolean remove(String code);

    List<StatutoryReturnNotice> list();
}
