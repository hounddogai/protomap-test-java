package com.acme.finance.regreport.statutoryreturn.score;

import java.util.List;

/** A rule a legacy statutory return score must pass. Check returns its problems, or none. */
public interface LegacyStatutoryReturnScoreRule {
    List<String> check(LegacyStatutoryReturnScore item);
}
