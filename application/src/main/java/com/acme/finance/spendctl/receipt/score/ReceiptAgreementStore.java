package com.acme.finance.spendctl.receipt.score;

import java.util.List;
import java.util.Optional;

/** Keeps receipt agreements by code. */
public interface ReceiptAgreementStore {
    Optional<ReceiptAgreement> find(String code);

    void save(ReceiptAgreement item);

    boolean remove(String code);

    List<ReceiptAgreement> list();
}
