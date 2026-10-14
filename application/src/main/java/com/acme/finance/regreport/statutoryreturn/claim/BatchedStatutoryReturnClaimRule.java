package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.List;

/** A rule a batched statutory return claim must pass. Check returns its problems, or none. */
public interface BatchedStatutoryReturnClaimRule {
    List<String> check(BatchedStatutoryReturnClaim item);
}
