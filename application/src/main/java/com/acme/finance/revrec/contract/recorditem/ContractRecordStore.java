package com.acme.finance.revrec.contract.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps contract records by code. */
public interface ContractRecordStore {
    Optional<ContractRecord> find(String code);

    void save(ContractRecord item);

    boolean remove(String code);

    List<ContractRecord> list();
}
