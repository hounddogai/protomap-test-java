package com.acme.finance.revrec.contract.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps contract summaries by code. */
public interface ContractSummaryStore {
    Optional<ContractSummary> find(String code);

    void save(ContractSummary item);

    boolean remove(String code);

    List<ContractSummary> list();
}
