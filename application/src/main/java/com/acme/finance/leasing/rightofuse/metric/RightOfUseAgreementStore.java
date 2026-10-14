package com.acme.finance.leasing.rightofuse.metric;

import java.util.List;
import java.util.Optional;

/** Keeps right of use agreements by code. */
public interface RightOfUseAgreementStore {
    Optional<RightOfUseAgreement> find(String code);

    void save(RightOfUseAgreement item);

    boolean remove(String code);

    List<RightOfUseAgreement> list();
}
