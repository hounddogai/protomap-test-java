package com.acme.finance.leasing.rightofuse.tier;

import java.util.List;

/** A rule a right of use slot must pass. Check returns its problems, or none. */
public interface RightOfUseSlotRule {
    List<String> check(RightOfUseSlot item);
}
