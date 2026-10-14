package com.acme.finance.leasing.rightofuse.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps right of use reviews by code. */
public interface RightOfUseReviewStore {
    Optional<RightOfUseReview> find(String code);

    void save(RightOfUseReview item);

    boolean remove(String code);

    List<RightOfUseReview> list();
}
