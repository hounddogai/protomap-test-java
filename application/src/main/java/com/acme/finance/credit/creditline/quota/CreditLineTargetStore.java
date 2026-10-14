package com.acme.finance.credit.creditline.quota;

import java.util.List;
import java.util.Optional;

/** Keeps credit line targets by code. */
public interface CreditLineTargetStore {
    Optional<CreditLineTarget> find(String code);

    void save(CreditLineTarget item);

    boolean remove(String code);

    List<CreditLineTarget> list();
}
