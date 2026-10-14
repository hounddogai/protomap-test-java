package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.List;
import java.util.Optional;

/** Keeps cash position agreements by code. */
public interface CashPositionAgreementStore {
    Optional<CashPositionAgreement> find(String code);

    void save(CashPositionAgreement item);

    boolean remove(String code);

    List<CashPositionAgreement> list();
}
