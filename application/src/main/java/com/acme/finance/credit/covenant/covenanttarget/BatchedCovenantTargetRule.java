package com.acme.finance.credit.covenant.covenanttarget;

import java.util.List;

/** A rule a batched covenant target must pass. Check returns its problems, or none. */
public interface BatchedCovenantTargetRule {
    List<String> check(BatchedCovenantTarget item);
}
