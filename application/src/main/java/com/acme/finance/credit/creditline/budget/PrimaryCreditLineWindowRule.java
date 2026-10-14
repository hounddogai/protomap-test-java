package com.acme.finance.credit.creditline.budget;

import java.util.List;

/** A rule a primary credit line window must pass. Check returns its problems, or none. */
public interface PrimaryCreditLineWindowRule {
    List<String> check(PrimaryCreditLineWindow item);
}
