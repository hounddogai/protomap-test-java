package com.acme.finance.credit.creditline.notice;

import java.util.List;
import java.util.Optional;

/** Keeps credit line notices by code. */
public interface CreditLineNoticeStore {
    Optional<CreditLineNotice> find(String code);

    void save(CreditLineNotice item);

    boolean remove(String code);

    List<CreditLineNotice> list();
}
