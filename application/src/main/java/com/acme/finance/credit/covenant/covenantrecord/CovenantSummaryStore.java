package com.acme.finance.credit.covenant.covenantrecord;

import java.util.List;
import java.util.Optional;

/** Keeps covenant summaries by code. */
public interface CovenantSummaryStore {
    Optional<CovenantSummary> find(String code);

    void save(CovenantSummary item);

    boolean remove(String code);

    List<CovenantSummary> list();
}
