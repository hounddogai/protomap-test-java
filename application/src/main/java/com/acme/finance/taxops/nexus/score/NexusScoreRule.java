package com.acme.finance.taxops.nexus.score;

import java.util.List;

/** A rule a nexus score must pass. Check returns its problems, or none. */
public interface NexusScoreRule {
    List<String> check(NexusScore item);
}
