package com.acme.finance.taxops.filing.recorditem;

import java.util.List;

/** A rule a filing record must pass. Check returns its problems, or none. */
public interface FilingRecordRule {
    List<String> check(FilingRecord item);
}
