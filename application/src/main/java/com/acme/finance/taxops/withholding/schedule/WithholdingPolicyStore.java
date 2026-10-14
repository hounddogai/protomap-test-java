package com.acme.finance.taxops.withholding.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps withholding policies by code. */
public interface WithholdingPolicyStore {
    Optional<WithholdingPolicy> find(String code);

    void save(WithholdingPolicy item);

    boolean remove(String code);

    List<WithholdingPolicy> list();
}
