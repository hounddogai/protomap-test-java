package com.acme.finance.investor.fund.agreement;

import java.util.List;

/** A rule a pending fund slot must pass. Check returns its problems, or none. */
public interface PendingFundSlotRule {
    List<String> check(PendingFundSlot item);
}
