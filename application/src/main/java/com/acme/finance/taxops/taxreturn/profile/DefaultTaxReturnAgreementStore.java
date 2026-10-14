package com.acme.finance.taxops.taxreturn.profile;

import java.util.List;
import java.util.Optional;

/** Keeps default tax return agreements by code. */
public interface DefaultTaxReturnAgreementStore {
    Optional<DefaultTaxReturnAgreement> find(String code);

    void save(DefaultTaxReturnAgreement item);

    boolean remove(String code);

    List<DefaultTaxReturnAgreement> list();
}
