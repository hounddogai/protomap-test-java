package com.acme.finance.taxops.filing.manifest;

import java.util.List;

/** A rule a filing digest must pass. Check returns its problems, or none. */
public interface FilingDigestRule {
    List<String> check(FilingDigest item);
}
