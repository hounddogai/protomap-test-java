package com.acme.finance.leasing.amortization.notice;

import java.util.List;

/** A rule a amortization notice must pass. Check returns its problems, or none. */
public interface AmortizationNoticeRule {
    List<String> check(AmortizationNotice item);
}
