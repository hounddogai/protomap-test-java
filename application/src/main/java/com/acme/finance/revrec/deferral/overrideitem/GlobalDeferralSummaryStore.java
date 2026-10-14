package com.acme.finance.revrec.deferral.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps global deferral summaries by code. */
public interface GlobalDeferralSummaryStore {
    Optional<GlobalDeferralSummary> find(String code);

    void save(GlobalDeferralSummary item);

    boolean remove(String code);

    List<GlobalDeferralSummary> list();
}
