package com.acme.finance.credit.limitbreach.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps pending limit breach digests by code. */
public interface PendingLimitBreachDigestStore {
    Optional<PendingLimitBreachDigest> find(String code);

    void save(PendingLimitBreachDigest item);

    boolean remove(String code);

    List<PendingLimitBreachDigest> list();
}
