package com.acme.finance.leasing.rightofuse.mapping;

import java.util.List;

/** A rule a regional right of use mapping must pass. Check returns its problems, or none. */
public interface RegionalRightOfUseMappingRule {
    List<String> check(RegionalRightOfUseMapping item);
}
