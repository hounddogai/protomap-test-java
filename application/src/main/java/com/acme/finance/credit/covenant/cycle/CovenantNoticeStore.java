package com.acme.finance.credit.covenant.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps covenant notices by code. */
public interface CovenantNoticeStore {
    Optional<CovenantNotice> find(String code);

    void save(CovenantNotice item);

    boolean remove(String code);

    List<CovenantNotice> list();
}
