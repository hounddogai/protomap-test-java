package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled elimination notices by code. */
public interface ScheduledEliminationNoticeStore {
    Optional<ScheduledEliminationNotice> find(String code);

    void save(ScheduledEliminationNotice item);

    boolean remove(String code);

    List<ScheduledEliminationNotice> list();
}
