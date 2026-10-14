package com.acme.finance.cashmgmt.pool.template;

import java.util.List;

/** A rule a pool slot must pass. Check returns its problems, or none. */
public interface PoolSlotRule {
    List<String> check(PoolSlot item);
}
