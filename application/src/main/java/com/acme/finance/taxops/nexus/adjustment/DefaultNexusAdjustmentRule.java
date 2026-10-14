package com.acme.finance.taxops.nexus.adjustment;

import java.util.List;

/** A rule a default nexus adjustment must pass. Check returns its problems, or none. */
public interface DefaultNexusAdjustmentRule {
    List<String> check(DefaultNexusAdjustment item);
}
