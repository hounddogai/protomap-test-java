package com.acme.finance.taxops.provision.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps provision reviews by code. */
public interface ProvisionReviewStore {
    Optional<ProvisionReview> find(String code);

    void save(ProvisionReview item);

    boolean remove(String code);

    List<ProvisionReview> list();
}
