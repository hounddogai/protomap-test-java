package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.List;

/** A rule a statutory return claim must pass. Check returns its problems, or none. */
public interface StatutoryReturnClaimRule {
    List<String> check(StatutoryReturnClaim item);
}
