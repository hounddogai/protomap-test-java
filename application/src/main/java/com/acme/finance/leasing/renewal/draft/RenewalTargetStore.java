package com.acme.finance.leasing.renewal.draft;

import java.util.List;
import java.util.Optional;

/** Keeps renewal targets by code. */
public interface RenewalTargetStore {
    Optional<RenewalTarget> find(String code);

    void save(RenewalTarget item);

    boolean remove(String code);

    List<RenewalTarget> list();
}
