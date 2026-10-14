package com.acme.finance.cashmgmt.pool.entry;

import java.util.List;

/** A rule a fallback pool entry must pass. Check returns its problems, or none. */
public interface FallbackPoolEntryRule {
    List<String> check(FallbackPoolEntry item);
}
