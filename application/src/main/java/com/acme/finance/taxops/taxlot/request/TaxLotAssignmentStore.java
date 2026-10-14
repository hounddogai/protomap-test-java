package com.acme.finance.taxops.taxlot.request;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot assignments by code. */
public interface TaxLotAssignmentStore {
    Optional<TaxLotAssignment> find(String code);

    void save(TaxLotAssignment item);

    boolean remove(String code);

    List<TaxLotAssignment> list();
}
