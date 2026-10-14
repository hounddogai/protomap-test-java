package com.acme.finance.investor.nav.checkpoint;

import java.util.List;

/** A rule a nav checkpoint must pass. Check returns its problems, or none. */
public interface NavCheckpointRule {
    List<String> check(NavCheckpoint item);
}
