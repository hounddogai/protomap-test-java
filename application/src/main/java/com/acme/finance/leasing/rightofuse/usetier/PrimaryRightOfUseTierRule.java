package com.acme.finance.leasing.rightofuse.usetier;

import java.util.List;

/** A rule a primary right of use tier must pass. Check returns its problems, or none. */
public interface PrimaryRightOfUseTierRule {
    List<String> check(PrimaryRightOfUseTier item);
}
