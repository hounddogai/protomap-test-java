package com.acme.finance.investor.distribution.batch;

import java.util.List;
import java.util.Optional;

/** Keeps distribution windows by code. */
public interface DistributionWindowStore {
    Optional<DistributionWindow> find(String code);

    void save(DistributionWindow item);

    boolean remove(String code);

    List<DistributionWindow> list();
}
