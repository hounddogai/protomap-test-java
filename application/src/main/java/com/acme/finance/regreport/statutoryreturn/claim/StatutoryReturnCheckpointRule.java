package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.List;

/** A rule a statutory return checkpoint must pass. Check returns its problems, or none. */
public interface StatutoryReturnCheckpointRule {
    List<String> check(StatutoryReturnCheckpoint item);
}
