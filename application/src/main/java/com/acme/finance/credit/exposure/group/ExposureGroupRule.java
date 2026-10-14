package com.acme.finance.credit.exposure.group;

import java.util.List;

/** A rule a exposure group must pass. Check returns its problems, or none. */
public interface ExposureGroupRule {
    List<String> check(ExposureGroup item);
}
