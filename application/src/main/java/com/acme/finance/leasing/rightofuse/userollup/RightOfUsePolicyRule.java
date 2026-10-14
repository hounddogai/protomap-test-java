package com.acme.finance.leasing.rightofuse.userollup;

import java.util.List;

/** A rule a right of use policy must pass. Check returns its problems, or none. */
public interface RightOfUsePolicyRule {
    List<String> check(RightOfUsePolicy item);
}
