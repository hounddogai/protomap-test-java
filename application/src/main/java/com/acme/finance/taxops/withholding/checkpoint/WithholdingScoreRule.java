package com.acme.finance.taxops.withholding.checkpoint;

import java.util.List;

/** A rule a withholding score must pass. Check returns its problems, or none. */
public interface WithholdingScoreRule {
    List<String> check(WithholdingScore item);
}
