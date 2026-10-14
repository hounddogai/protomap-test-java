package com.acme.finance.fpna.variance.metric;

import java.util.List;
import java.util.Optional;

/** Keeps variance agreements by code. */
public interface VarianceAgreementStore {
    Optional<VarianceAgreement> find(String code);

    void save(VarianceAgreement item);

    boolean remove(String code);

    List<VarianceAgreement> list();
}
