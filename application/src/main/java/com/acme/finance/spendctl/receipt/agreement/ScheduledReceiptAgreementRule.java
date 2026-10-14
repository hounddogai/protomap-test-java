package com.acme.finance.spendctl.receipt.agreement;

import java.util.List;

/** A rule a scheduled receipt agreement must pass. Check returns its problems, or none. */
public interface ScheduledReceiptAgreementRule {
    List<String> check(ScheduledReceiptAgreement item);
}
