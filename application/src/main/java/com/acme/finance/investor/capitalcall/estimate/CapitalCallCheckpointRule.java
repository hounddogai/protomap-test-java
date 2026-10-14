package com.acme.finance.investor.capitalcall.estimate;

import java.util.List;

/** A rule a capital call checkpoint must pass. Check returns its problems, or none. */
public interface CapitalCallCheckpointRule {
    List<String> check(CapitalCallCheckpoint item);
}
