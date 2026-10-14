package com.acme.finance.taxops.withholding.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps withholding requests by code. */
public interface WithholdingRequestStore {
    Optional<WithholdingRequest> find(String code);

    void save(WithholdingRequest item);

    boolean remove(String code);

    List<WithholdingRequest> list();
}
