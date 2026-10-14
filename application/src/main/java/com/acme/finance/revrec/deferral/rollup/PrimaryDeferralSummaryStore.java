package com.acme.finance.revrec.deferral.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps primary deferral summaries by code. */
public interface PrimaryDeferralSummaryStore {
    Optional<PrimaryDeferralSummary> find(String code);

    void save(PrimaryDeferralSummary item);

    boolean remove(String code);

    List<PrimaryDeferralSummary> list();
}
