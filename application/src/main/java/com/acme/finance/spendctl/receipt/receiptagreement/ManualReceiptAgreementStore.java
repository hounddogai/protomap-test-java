package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.List;
import java.util.Optional;

/** Keeps manual receipt agreements by code. */
public interface ManualReceiptAgreementStore {
    Optional<ManualReceiptAgreement> find(String code);

    void save(ManualReceiptAgreement item);

    boolean remove(String code);

    List<ManualReceiptAgreement> list();
}
