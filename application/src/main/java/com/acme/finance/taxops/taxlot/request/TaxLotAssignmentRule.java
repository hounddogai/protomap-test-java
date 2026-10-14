package com.acme.finance.taxops.taxlot.request;

import java.util.List;

/** A rule a tax lot assignment must pass. Check returns its problems, or none. */
public interface TaxLotAssignmentRule {
    List<String> check(TaxLotAssignment item);
}
