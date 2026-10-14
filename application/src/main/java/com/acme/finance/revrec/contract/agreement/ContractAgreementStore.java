package com.acme.finance.revrec.contract.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps contract agreements by code. */
public interface ContractAgreementStore {
    Optional<ContractAgreement> find(String code);

    void save(ContractAgreement item);

    boolean remove(String code);

    List<ContractAgreement> list();
}
