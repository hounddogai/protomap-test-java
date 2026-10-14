package com.acme.finance.taxops.withholding.template;

import java.util.List;

/** A rule a fallback withholding digest must pass. Check returns its problems, or none. */
public interface FallbackWithholdingDigestRule {
    List<String> check(FallbackWithholdingDigest item);
}
