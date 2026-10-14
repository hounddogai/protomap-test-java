package com.acme.finance.revrec.billing.template;

import java.util.List;
import java.util.Optional;

/** Keeps billing agreements by code. */
public interface BillingAgreementStore {
    Optional<BillingAgreement> find(String code);

    void save(BillingAgreement item);

    boolean remove(String code);

    List<BillingAgreement> list();
}
