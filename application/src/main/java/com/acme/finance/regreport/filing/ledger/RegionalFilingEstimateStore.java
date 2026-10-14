package com.acme.finance.regreport.filing.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps regional filing estimates by code. */
public interface RegionalFilingEstimateStore {
    Optional<RegionalFilingEstimate> find(String code);

    void save(RegionalFilingEstimate item);

    boolean remove(String code);

    List<RegionalFilingEstimate> list();
}
