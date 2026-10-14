package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.List;
import java.util.Optional;

/** Keeps default liquidity milestones by code. */
public interface DefaultLiquidityMilestoneStore {
    Optional<DefaultLiquidityMilestone> find(String code);

    void save(DefaultLiquidityMilestone item);

    boolean remove(String code);

    List<DefaultLiquidityMilestone> list();
}
