package com.acme.finance.cashmgmt.sweep.score;

import java.util.List;

/** A rule a sweep score must pass. Check returns its problems, or none. */
public interface SweepScoreRule {
    List<String> check(SweepScore item);
}
