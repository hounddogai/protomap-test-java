package com.acme.finance.cashmgmt.pool.poolbudget;

import java.util.List;

/** A rule a fallback pool policy must pass. Check returns its problems, or none. */
public interface FallbackPoolPolicyRule {
    List<String> check(FallbackPoolPolicy item);
}
