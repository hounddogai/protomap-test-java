package com.acme.finance.revrec.deferral.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps deferral claims by code. */
public interface DeferralClaimStore {
    Optional<DeferralClaim> find(String code);

    void save(DeferralClaim item);

    boolean remove(String code);

    List<DeferralClaim> list();
}
