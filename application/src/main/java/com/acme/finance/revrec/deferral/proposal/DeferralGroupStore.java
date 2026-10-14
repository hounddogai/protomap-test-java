package com.acme.finance.revrec.deferral.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps deferral groups by code. */
public interface DeferralGroupStore {
    Optional<DeferralGroup> find(String code);

    void save(DeferralGroup item);

    boolean remove(String code);

    List<DeferralGroup> list();
}
