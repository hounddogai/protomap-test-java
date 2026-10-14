package com.acme.finance.taxops.taxlot.exception;

import java.util.List;

/** A rule a tax lot exception must pass. Check returns its problems, or none. */
public interface TaxLotExceptionRule {
    List<String> check(TaxLotException item);
}
