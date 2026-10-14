package com.acme.finance.leasing.rightofuse.request;

import java.util.List;

/** A rule a rolling right of use record must pass. Check returns its problems, or none. */
public interface RollingRightOfUseRecordRule {
    List<String> check(RollingRightOfUseRecord item);
}
