package com.acme.finance.revrec.deferral.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps capped deferral records by code. */
public interface CappedDeferralRecordStore {
    Optional<CappedDeferralRecord> find(String code);

    void save(CappedDeferralRecord item);

    boolean remove(String code);

    List<CappedDeferralRecord> list();
}
