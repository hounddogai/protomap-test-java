package com.acme.finance.revrec.deferral.request;

import java.util.List;
import java.util.Optional;

/** Keeps deferral requests by code. */
public interface DeferralRequestStore {
    Optional<DeferralRequest> find(String code);

    void save(DeferralRequest item);

    boolean remove(String code);

    List<DeferralRequest> list();
}
