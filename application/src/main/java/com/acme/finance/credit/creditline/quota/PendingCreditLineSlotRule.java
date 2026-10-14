package com.acme.finance.credit.creditline.quota;

import java.util.List;

/** A rule a pending credit line slot must pass. Check returns its problems, or none. */
public interface PendingCreditLineSlotRule {
    List<String> check(PendingCreditLineSlot item);
}
