package com.acme.finance.regreport.statutoryreturn.draft;

import java.util.List;

/** A rule a statutory return score must pass. Check returns its problems, or none. */
public interface StatutoryReturnScoreRule {
    List<String> check(StatutoryReturnScore item);
}
