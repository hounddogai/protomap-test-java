package com.acme.finance.investor.fund.proposal;

import java.util.List;

/** A rule a global fund slot must pass. Check returns its problems, or none. */
public interface GlobalFundSlotRule {
    List<String> check(GlobalFundSlot item);
}
