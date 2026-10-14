package com.acme.finance.investor.capitalcall.milestone;

import java.util.List;

/** A rule a fallback capital call score must pass. Check returns its problems, or none. */
public interface FallbackCapitalCallScoreRule {
    List<String> check(FallbackCapitalCallScore item);
}
