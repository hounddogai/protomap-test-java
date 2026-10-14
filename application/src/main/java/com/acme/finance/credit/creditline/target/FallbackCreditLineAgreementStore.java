package com.acme.finance.credit.creditline.target;

import java.util.List;
import java.util.Optional;

/** Keeps fallback credit line agreements by code. */
public interface FallbackCreditLineAgreementStore {
    Optional<FallbackCreditLineAgreement> find(String code);

    void save(FallbackCreditLineAgreement item);

    boolean remove(String code);

    List<FallbackCreditLineAgreement> list();
}
