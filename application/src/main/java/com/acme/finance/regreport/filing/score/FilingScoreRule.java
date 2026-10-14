package com.acme.finance.regreport.filing.score;

import java.util.List;

/** A rule a filing score must pass. Check returns its problems, or none. */
public interface FilingScoreRule {
    List<String> check(FilingScore item);
}
