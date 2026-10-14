package com.acme.finance.closeops.consolidation.cycle;

import java.util.List;

/** A rule a consolidation mapping must pass. Check returns its problems, or none. */
public interface ConsolidationMappingRule {
    List<String> check(ConsolidationMapping item);
}
