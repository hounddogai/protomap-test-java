package com.acme.finance.cashmgmt.liquidity.draft;

import java.util.List;
import java.util.Optional;

/** Keeps liquidity audits by code. */
public interface LiquidityAuditStore {
    Optional<LiquidityAudit> find(String code);

    void save(LiquidityAudit item);

    boolean remove(String code);

    List<LiquidityAudit> list();
}
