package com.acme.finance.taxops.filing.audit;

import java.util.List;
import java.util.Optional;

/** Keeps filing agreements by code. */
public interface FilingAgreementStore {
    Optional<FilingAgreement> find(String code);

    void save(FilingAgreement item);

    boolean remove(String code);

    List<FilingAgreement> list();
}
