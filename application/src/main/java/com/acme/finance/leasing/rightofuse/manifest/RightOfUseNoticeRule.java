package com.acme.finance.leasing.rightofuse.manifest;

import java.util.List;

/** A rule a right of use notice must pass. Check returns its problems, or none. */
public interface RightOfUseNoticeRule {
    List<String> check(RightOfUseNotice item);
}
