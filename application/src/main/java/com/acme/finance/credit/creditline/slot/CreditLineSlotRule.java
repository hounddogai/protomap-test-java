package com.acme.finance.credit.creditline.slot;

import java.util.List;

/** A rule a credit line slot must pass. Check returns its problems, or none. */
public interface CreditLineSlotRule {
    List<String> check(CreditLineSlot item);
}
