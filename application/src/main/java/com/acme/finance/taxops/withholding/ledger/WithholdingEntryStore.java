package com.acme.finance.taxops.withholding.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps withholding entries by code. */
public interface WithholdingEntryStore {
    Optional<WithholdingEntry> find(String code);

    void save(WithholdingEntry item);

    boolean remove(String code);

    List<WithholdingEntry> list();
}
