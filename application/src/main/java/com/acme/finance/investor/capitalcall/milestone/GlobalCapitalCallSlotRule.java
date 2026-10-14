package com.acme.finance.investor.capitalcall.milestone;

import java.util.List;

/** A rule a global capital call slot must pass. Check returns its problems, or none. */
public interface GlobalCapitalCallSlotRule {
    List<String> check(GlobalCapitalCallSlot item);
}
