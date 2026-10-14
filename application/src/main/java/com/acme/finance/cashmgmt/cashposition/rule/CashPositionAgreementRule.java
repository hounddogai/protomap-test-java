package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.List;

/** A rule a cash position agreement must pass. Check returns its problems, or none. */
public interface CashPositionAgreementRule {
    List<String> check(CashPositionAgreement item);
}
