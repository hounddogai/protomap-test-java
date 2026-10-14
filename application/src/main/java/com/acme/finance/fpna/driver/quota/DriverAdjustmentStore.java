package com.acme.finance.fpna.driver.quota;

import java.util.List;
import java.util.Optional;

/** Keeps driver adjustments by code. */
public interface DriverAdjustmentStore {
    Optional<DriverAdjustment> find(String code);

    void save(DriverAdjustment item);

    boolean remove(String code);

    List<DriverAdjustment> list();
}
