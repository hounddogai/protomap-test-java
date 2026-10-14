package com.acme.finance.leasing.remeasurement.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement proposals by code. */
public interface RemeasurementProposalStore {
    Optional<RemeasurementProposal> find(String code);

    void save(RemeasurementProposal item);

    boolean remove(String code);

    List<RemeasurementProposal> list();
}
