package com.acme.finance.revrec.deferral.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps deferral exceptions by code. */
public interface DeferralExceptionStore {
    Optional<DeferralException> find(String code);

    void save(DeferralException item);

    boolean remove(String code);

    List<DeferralException> list();
}
