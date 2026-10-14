package com.acme.finance.regreport.filing.filingcheckpoint;

import java.util.List;
import java.util.Optional;

/** Keeps filing baselines by code. */
public interface FilingBaselineStore {
    Optional<FilingBaseline> find(String code);

    void save(FilingBaseline item);

    boolean remove(String code);

    List<FilingBaseline> list();
}
