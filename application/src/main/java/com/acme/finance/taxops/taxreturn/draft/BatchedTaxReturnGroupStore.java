package com.acme.finance.taxops.taxreturn.draft;

import java.util.List;
import java.util.Optional;

/** Keeps batched tax return groups by code. */
public interface BatchedTaxReturnGroupStore {
    Optional<BatchedTaxReturnGroup> find(String code);

    void save(BatchedTaxReturnGroup item);

    boolean remove(String code);

    List<BatchedTaxReturnGroup> list();
}
