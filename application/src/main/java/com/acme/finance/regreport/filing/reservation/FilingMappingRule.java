package com.acme.finance.regreport.filing.reservation;

import java.util.List;

/** A rule a filing mapping must pass. Check returns its problems, or none. */
public interface FilingMappingRule {
    List<String> check(FilingMapping item);
}
