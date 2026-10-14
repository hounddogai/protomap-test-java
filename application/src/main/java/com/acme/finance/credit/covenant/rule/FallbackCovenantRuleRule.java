package com.acme.finance.credit.covenant.rule;

import java.util.List;

/** A rule a fallback covenant rule must pass. Check returns its problems, or none. */
public interface FallbackCovenantRuleRule {
    List<String> check(FallbackCovenantRule item);
}
