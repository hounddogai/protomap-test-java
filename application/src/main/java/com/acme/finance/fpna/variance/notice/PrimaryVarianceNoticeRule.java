package com.acme.finance.fpna.variance.notice;

import java.util.List;

/** A rule a primary variance notice must pass. Check returns its problems, or none. */
public interface PrimaryVarianceNoticeRule {
    List<String> check(PrimaryVarianceNotice item);
}
