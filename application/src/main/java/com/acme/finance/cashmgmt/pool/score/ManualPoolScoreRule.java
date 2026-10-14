package com.acme.finance.cashmgmt.pool.score;

import java.util.List;

/** A rule a manual pool score must pass. Check returns its problems, or none. */
public interface ManualPoolScoreRule {
    List<String> check(ManualPoolScore item);
}
