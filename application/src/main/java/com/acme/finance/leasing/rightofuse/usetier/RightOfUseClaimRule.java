package com.acme.finance.leasing.rightofuse.usetier;

import java.util.List;

/** A rule a right of use claim must pass. Check returns its problems, or none. */
public interface RightOfUseClaimRule {
    List<String> check(RightOfUseClaim item);
}
