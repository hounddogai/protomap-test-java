package com.acme.finance.fpna.driver.milestone;

import java.util.List;

/** A rule a fallback driver digest must pass. Check returns its problems, or none. */
public interface FallbackDriverDigestRule {
    List<String> check(FallbackDriverDigest item);
}
