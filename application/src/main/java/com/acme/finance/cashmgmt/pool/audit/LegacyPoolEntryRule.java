package com.acme.finance.cashmgmt.pool.audit;

import java.util.List;

/** A rule a legacy pool entry must pass. Check returns its problems, or none. */
public interface LegacyPoolEntryRule {
    List<String> check(LegacyPoolEntry item);
}
