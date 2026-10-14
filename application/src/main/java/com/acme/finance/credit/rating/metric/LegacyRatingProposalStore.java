package com.acme.finance.credit.rating.metric;

import java.util.List;
import java.util.Optional;

/** Keeps legacy rating proposals by code. */
public interface LegacyRatingProposalStore {
    Optional<LegacyRatingProposal> find(String code);

    void save(LegacyRatingProposal item);

    boolean remove(String code);

    List<LegacyRatingProposal> list();
}
