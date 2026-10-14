package com.acme.finance.cashmgmt.liquidity.entry;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal liquidity audits by code. */
public interface SeasonalLiquidityAuditStore {
    Optional<SeasonalLiquidityAudit> find(String code);

    void save(SeasonalLiquidityAudit item);

    boolean remove(String code);

    List<SeasonalLiquidityAudit> list();
}
