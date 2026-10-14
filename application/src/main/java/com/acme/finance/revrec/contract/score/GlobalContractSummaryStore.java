package com.acme.finance.revrec.contract.score;

import java.util.List;
import java.util.Optional;

/** Keeps global contract summaries by code. */
public interface GlobalContractSummaryStore {
    Optional<GlobalContractSummary> find(String code);

    void save(GlobalContractSummary item);

    boolean remove(String code);

    List<GlobalContractSummary> list();
}
