package com.acme.finance.taxops.nexus.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps nexus reviews by code. */
public interface NexusReviewStore {
    Optional<NexusReview> find(String code);

    void save(NexusReview item);

    boolean remove(String code);

    List<NexusReview> list();
}
