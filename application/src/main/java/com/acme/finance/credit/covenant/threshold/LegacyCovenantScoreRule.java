package com.acme.finance.credit.covenant.threshold;

import java.util.List;

/** A rule a legacy covenant score must pass. Check returns its problems, or none. */
public interface LegacyCovenantScoreRule {
    List<String> check(LegacyCovenantScore item);
}
