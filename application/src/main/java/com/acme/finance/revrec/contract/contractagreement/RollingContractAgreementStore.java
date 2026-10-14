package com.acme.finance.revrec.contract.contractagreement;

import java.util.List;
import java.util.Optional;

/** Keeps rolling contract agreements by code. */
public interface RollingContractAgreementStore {
    Optional<RollingContractAgreement> find(String code);

    void save(RollingContractAgreement item);

    boolean remove(String code);

    List<RollingContractAgreement> list();
}
