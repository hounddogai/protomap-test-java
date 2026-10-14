package com.acme.finance.revrec.deferral.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps deferral estimates by code. */
public interface DeferralEstimateStore {
    Optional<DeferralEstimate> find(String code);

    void save(DeferralEstimate item);

    boolean remove(String code);

    List<DeferralEstimate> list();
}
