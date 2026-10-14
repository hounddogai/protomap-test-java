package com.acme.finance.taxops.filing.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps tiered filing agreements by code. */
public interface TieredFilingAgreementStore {
    Optional<TieredFilingAgreement> find(String code);

    void save(TieredFilingAgreement item);

    boolean remove(String code);

    List<TieredFilingAgreement> list();
}
