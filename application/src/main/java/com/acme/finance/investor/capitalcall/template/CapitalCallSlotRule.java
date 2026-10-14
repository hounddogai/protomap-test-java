package com.acme.finance.investor.capitalcall.template;

import java.util.List;

/** A rule a capital call slot must pass. Check returns its problems, or none. */
public interface CapitalCallSlotRule {
    List<String> check(CapitalCallSlot item);
}
