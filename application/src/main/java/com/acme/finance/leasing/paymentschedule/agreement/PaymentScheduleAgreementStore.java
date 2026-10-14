package com.acme.finance.leasing.paymentschedule.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps payment schedule agreements by code. */
public interface PaymentScheduleAgreementStore {
    Optional<PaymentScheduleAgreement> find(String code);

    void save(PaymentScheduleAgreement item);

    boolean remove(String code);

    List<PaymentScheduleAgreement> list();
}
