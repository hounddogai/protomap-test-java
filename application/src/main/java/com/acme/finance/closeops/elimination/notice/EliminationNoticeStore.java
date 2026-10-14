package com.acme.finance.closeops.elimination.notice;

import java.util.List;
import java.util.Optional;

/** Keeps elimination notices by code. */
public interface EliminationNoticeStore {
    Optional<EliminationNotice> find(String code);

    void save(EliminationNotice item);

    boolean remove(String code);

    List<EliminationNotice> list();
}
