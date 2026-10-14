package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps pending remeasurement proposals by code. */
public interface PendingRemeasurementProposalStore {
    Optional<PendingRemeasurementProposal> find(String code);

    void save(PendingRemeasurementProposal item);

    boolean remove(String code);

    List<PendingRemeasurementProposal> list();
}
