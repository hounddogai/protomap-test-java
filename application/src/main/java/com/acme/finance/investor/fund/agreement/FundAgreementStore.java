package com.acme.finance.investor.fund.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps fund agreements by code. */
public interface FundAgreementStore {
    Optional<FundAgreement> find(String code);

    void save(FundAgreement item);

    boolean remove(String code);

    List<FundAgreement> list();
}
