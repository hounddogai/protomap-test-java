package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import java.util.List;

/** A rule a receipt schedule must pass. Check returns its problems, or none. */
public interface ReceiptScheduleRule {
    List<String> check(ReceiptSchedule item);
}
