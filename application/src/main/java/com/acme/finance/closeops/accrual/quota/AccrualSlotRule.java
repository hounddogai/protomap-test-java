package com.acme.finance.closeops.accrual.quota;

import java.util.List;

/** A rule a accrual slot must pass. Check returns its problems, or none. */
public interface AccrualSlotRule {
    List<String> check(AccrualSlot item);
}
