package com.acme.finance.leasing.rightofuse.exception;

import java.util.List;
import java.util.Optional;

/** Keeps right of use summaries by code. */
public interface RightOfUseSummaryStore {
    Optional<RightOfUseSummary> find(String code);

    void save(RightOfUseSummary item);

    boolean remove(String code);

    List<RightOfUseSummary> list();
}
