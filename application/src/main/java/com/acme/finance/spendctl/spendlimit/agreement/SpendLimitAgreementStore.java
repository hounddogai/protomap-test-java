package com.acme.finance.spendctl.spendlimit.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit agreements by code. */
public interface SpendLimitAgreementStore {
    Optional<SpendLimitAgreement> find(String code);

    void save(SpendLimitAgreement item);

    boolean remove(String code);

    List<SpendLimitAgreement> list();
}
