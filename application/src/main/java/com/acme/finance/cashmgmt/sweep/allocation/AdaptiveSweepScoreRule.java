package com.acme.finance.cashmgmt.sweep.allocation;

import java.util.List;

/** A rule a adaptive sweep score must pass. Check returns its problems, or none. */
public interface AdaptiveSweepScoreRule {
    List<String> check(AdaptiveSweepScore item);
}
