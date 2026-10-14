package com.acme.finance.taxops.taxlot.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps regional tax lot allocations by code. */
public interface RegionalTaxLotAllocationStore {
    Optional<RegionalTaxLotAllocation> find(String code);

    void save(RegionalTaxLotAllocation item);

    boolean remove(String code);

    List<RegionalTaxLotAllocation> list();
}
