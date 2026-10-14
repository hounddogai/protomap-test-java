package com.acme.finance.taxops.filing.request;

import java.util.List;

/** A rule a filing request must pass. Check returns its problems, or none. */
public interface FilingRequestRule {
    List<String> check(FilingRequest item);
}
