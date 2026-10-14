package com.acme.finance.taxops.filing.manifest;

import java.util.List;

/** A rule a filing target must pass. Check returns its problems, or none. */
public interface FilingTargetRule {
    List<String> check(FilingTarget item);
}
