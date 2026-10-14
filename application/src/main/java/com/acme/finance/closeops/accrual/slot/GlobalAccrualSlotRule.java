package com.acme.finance.closeops.accrual.slot;

import java.util.List;

/** A rule a global accrual slot must pass. Check returns its problems, or none. */
public interface GlobalAccrualSlotRule {
    List<String> check(GlobalAccrualSlot item);
}
