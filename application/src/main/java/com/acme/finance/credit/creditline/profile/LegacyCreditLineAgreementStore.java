package com.acme.finance.credit.creditline.profile;

import java.util.List;
import java.util.Optional;

/** Keeps legacy credit line agreements by code. */
public interface LegacyCreditLineAgreementStore {
    Optional<LegacyCreditLineAgreement> find(String code);

    void save(LegacyCreditLineAgreement item);

    boolean remove(String code);

    List<LegacyCreditLineAgreement> list();
}
