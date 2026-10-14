package com.acme.finance.investor.nav.digest;

import java.util.List;

/** A rule a lenient nav notice must pass. Check returns its problems, or none. */
public interface LenientNavNoticeRule {
    List<String> check(LenientNavNotice item);
}
