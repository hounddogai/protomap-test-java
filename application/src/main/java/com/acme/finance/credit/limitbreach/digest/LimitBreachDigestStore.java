package com.acme.finance.credit.limitbreach.digest;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach digests by code. */
public interface LimitBreachDigestStore {
    Optional<LimitBreachDigest> find(String code);

    void save(LimitBreachDigest item);

    boolean remove(String code);

    List<LimitBreachDigest> list();
}
