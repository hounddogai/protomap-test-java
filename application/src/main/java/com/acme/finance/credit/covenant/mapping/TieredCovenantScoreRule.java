package com.acme.finance.credit.covenant.mapping;

import java.util.List;

/** A rule a tiered covenant score must pass. Check returns its problems, or none. */
public interface TieredCovenantScoreRule {
    List<String> check(TieredCovenantScore item);
}
