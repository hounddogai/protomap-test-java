package com.acme.finance.leasing.renewal.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps renewal adjustments by code. */
public interface RenewalAdjustmentStore {
    Optional<RenewalAdjustment> find(String code);

    void save(RenewalAdjustment item);

    boolean remove(String code);

    List<RenewalAdjustment> list();
}
