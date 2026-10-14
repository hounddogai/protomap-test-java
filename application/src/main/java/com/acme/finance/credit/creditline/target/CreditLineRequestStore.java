package com.acme.finance.credit.creditline.target;

import java.util.List;
import java.util.Optional;

/** Keeps credit line requests by code. */
public interface CreditLineRequestStore {
    Optional<CreditLineRequest> find(String code);

    void save(CreditLineRequest item);

    boolean remove(String code);

    List<CreditLineRequest> list();
}
