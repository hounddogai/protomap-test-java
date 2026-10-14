package com.acme.finance.credit.rating.agreement;

import java.util.List;

/** A rule a rating agreement must pass. Check returns its problems, or none. */
public interface RatingAgreementRule {
    List<String> check(RatingAgreement item);
}
