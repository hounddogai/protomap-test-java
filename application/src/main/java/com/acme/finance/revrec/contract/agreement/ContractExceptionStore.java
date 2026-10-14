package com.acme.finance.revrec.contract.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps contract exceptions by code. */
public interface ContractExceptionStore {
    Optional<ContractException> find(String code);

    void save(ContractException item);

    boolean remove(String code);

    List<ContractException> list();
}
