package com.acme.finance.credit.exposure.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps exposure proposals by code. */
public interface ExposureProposalStore {
    Optional<ExposureProposal> find(String code);

    void save(ExposureProposal item);

    boolean remove(String code);

    List<ExposureProposal> list();
}
