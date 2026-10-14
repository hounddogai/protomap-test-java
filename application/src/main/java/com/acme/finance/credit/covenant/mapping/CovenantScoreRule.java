package com.acme.finance.credit.covenant.mapping;

import java.util.List;

/** A rule a covenant score must pass. Check returns its problems, or none. */
public interface CovenantScoreRule {
    List<String> check(CovenantScore item);
}
