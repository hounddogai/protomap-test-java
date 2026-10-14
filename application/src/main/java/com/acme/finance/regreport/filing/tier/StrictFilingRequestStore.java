package com.acme.finance.regreport.filing.tier;

import java.util.List;
import java.util.Optional;

/** Keeps strict filing requests by code. */
public interface StrictFilingRequestStore {
    Optional<StrictFilingRequest> find(String code);

    void save(StrictFilingRequest item);

    boolean remove(String code);

    List<StrictFilingRequest> list();
}
