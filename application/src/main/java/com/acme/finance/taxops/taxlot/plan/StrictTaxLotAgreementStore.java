package com.acme.finance.taxops.taxlot.plan;

import java.util.List;
import java.util.Optional;

/** Keeps strict tax lot agreements by code. */
public interface StrictTaxLotAgreementStore {
    Optional<StrictTaxLotAgreement> find(String code);

    void save(StrictTaxLotAgreement item);

    boolean remove(String code);

    List<StrictTaxLotAgreement> list();
}
