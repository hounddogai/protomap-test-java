package com.acme.finance.credit.creditline.segment;

import java.util.List;

/** A rule a regional credit line slot must pass. Check returns its problems, or none. */
public interface RegionalCreditLineSlotRule {
    List<String> check(RegionalCreditLineSlot item);
}
