package com.acme.finance.revrec.deferral.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps deferral agreements by code. */
public interface DeferralAgreementStore {
    Optional<DeferralAgreement> find(String code);

    void save(DeferralAgreement item);

    boolean remove(String code);

    List<DeferralAgreement> list();
}
