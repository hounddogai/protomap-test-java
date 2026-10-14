package com.acme.finance.fpna.headcountplan.template;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan agreements by code. */
public interface HeadcountPlanAgreementStore {
    Optional<HeadcountPlanAgreement> find(String code);

    void save(HeadcountPlanAgreement item);

    boolean remove(String code);

    List<HeadcountPlanAgreement> list();
}
