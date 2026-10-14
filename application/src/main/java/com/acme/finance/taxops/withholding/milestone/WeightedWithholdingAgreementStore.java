package com.acme.finance.taxops.withholding.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps weighted withholding agreements by code. */
public interface WeightedWithholdingAgreementStore {
    Optional<WeightedWithholdingAgreement> find(String code);

    void save(WeightedWithholdingAgreement item);

    boolean remove(String code);

    List<WeightedWithholdingAgreement> list();
}
