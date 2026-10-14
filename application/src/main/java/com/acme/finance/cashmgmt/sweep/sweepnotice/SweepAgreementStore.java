package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.List;
import java.util.Optional;

/** Keeps sweep agreements by code. */
public interface SweepAgreementStore {
    Optional<SweepAgreement> find(String code);

    void save(SweepAgreement item);

    boolean remove(String code);

    List<SweepAgreement> list();
}
