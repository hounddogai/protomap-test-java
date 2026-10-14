package com.acme.finance.spendctl.receipt.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled receipt agreements by code. */
public interface ScheduledReceiptAgreementStore {
    Optional<ScheduledReceiptAgreement> find(String code);

    void save(ScheduledReceiptAgreement item);

    boolean remove(String code);

    List<ScheduledReceiptAgreement> list();
}
