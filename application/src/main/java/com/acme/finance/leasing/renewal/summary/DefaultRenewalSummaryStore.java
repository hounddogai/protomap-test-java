package com.acme.finance.leasing.renewal.summary;

import java.util.List;
import java.util.Optional;

/** Keeps default renewal summaries by code. */
public interface DefaultRenewalSummaryStore {
    Optional<DefaultRenewalSummary> find(String code);

    void save(DefaultRenewalSummary item);

    boolean remove(String code);

    List<DefaultRenewalSummary> list();
}
