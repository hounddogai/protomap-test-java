package com.acme.finance.cashmgmt.forecast.policy;

import java.util.List;
import java.util.Optional;

/** Keeps forecast proposals by code. */
public interface ForecastProposalStore {
    Optional<ForecastProposal> find(String code);

    void save(ForecastProposal item);

    boolean remove(String code);

    List<ForecastProposal> list();
}
