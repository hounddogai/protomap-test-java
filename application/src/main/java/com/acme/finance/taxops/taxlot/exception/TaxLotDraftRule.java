package com.acme.finance.taxops.taxlot.exception;

import java.util.List;

/** A rule a tax lot draft must pass. Check returns its problems, or none. */
public interface TaxLotDraftRule {
    List<String> check(TaxLotDraft item);
}
