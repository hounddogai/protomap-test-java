package com.acme.finance.closeops.consolidation.request;

import java.util.List;

/** A rule a consolidation exception must pass. Check returns its problems, or none. */
public interface ConsolidationExceptionRule {
    List<String> check(ConsolidationException item);
}
