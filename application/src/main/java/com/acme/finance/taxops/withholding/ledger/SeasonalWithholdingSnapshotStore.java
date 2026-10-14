package com.acme.finance.taxops.withholding.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal withholding snapshots by code. */
public interface SeasonalWithholdingSnapshotStore {
    Optional<SeasonalWithholdingSnapshot> find(String code);

    void save(SeasonalWithholdingSnapshot item);

    boolean remove(String code);

    List<SeasonalWithholdingSnapshot> list();
}
