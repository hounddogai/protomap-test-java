package com.acme.finance.revrec.deferral.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps deferral ledgers by code. */
public interface DeferralLedgerStore {
    Optional<DeferralLedger> find(String code);

    void save(DeferralLedger item);

    boolean remove(String code);

    List<DeferralLedger> list();
}
