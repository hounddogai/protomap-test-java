package com.acme.finance.fpna.headcountplan.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan proposals by code. */
public interface HeadcountPlanProposalStore {
    Optional<HeadcountPlanProposal> find(String code);

    void save(HeadcountPlanProposal item);

    boolean remove(String code);

    List<HeadcountPlanProposal> list();
}
