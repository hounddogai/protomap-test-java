package com.acme.finance.taxops.taxlot.tier;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot agreements by code. */
public interface TaxLotAgreementStore {
    Optional<TaxLotAgreement> find(String code);

    void save(TaxLotAgreement item);

    boolean remove(String code);

    List<TaxLotAgreement> list();
}
