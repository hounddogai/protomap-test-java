package com.acme.finance.credit.creditline.budget;

import java.util.List;
import java.util.Optional;

/** Keeps credit line agreements by code. */
public interface CreditLineAgreementStore {
    Optional<CreditLineAgreement> find(String code);

    void save(CreditLineAgreement item);

    boolean remove(String code);

    List<CreditLineAgreement> list();
}
