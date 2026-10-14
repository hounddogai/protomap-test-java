package com.acme.finance.taxops.taxlot.review;

import java.util.List;

/** A rule a tax lot template must pass. Check returns its problems, or none. */
public interface TaxLotTemplateRule {
    List<String> check(TaxLotTemplate item);
}
