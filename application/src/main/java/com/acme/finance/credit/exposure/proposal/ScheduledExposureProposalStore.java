package com.acme.finance.credit.exposure.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled exposure proposals by code. */
public interface ScheduledExposureProposalStore {
    Optional<ScheduledExposureProposal> find(String code);

    void save(ScheduledExposureProposal item);

    boolean remove(String code);

    List<ScheduledExposureProposal> list();
}
