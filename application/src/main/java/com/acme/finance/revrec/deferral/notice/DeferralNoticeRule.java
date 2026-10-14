package com.acme.finance.revrec.deferral.notice;

import java.util.List;

/** A rule a deferral notice must pass. Check returns its problems, or none. */
public interface DeferralNoticeRule {
    List<String> check(DeferralNotice item);
}
