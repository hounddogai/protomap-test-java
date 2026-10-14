package com.acme.finance.leasing.rightofuse.draft;

import java.util.List;

/** A rule a right of use record must pass. Check returns its problems, or none. */
public interface RightOfUseRecordRule {
    List<String> check(RightOfUseRecord item);
}
