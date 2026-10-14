package com.acme.finance.investor.fund.assignment;

import java.util.List;

/** A rule a fund slot must pass. Check returns its problems, or none. */
public interface FundSlotRule {
    List<String> check(FundSlot item);
}
