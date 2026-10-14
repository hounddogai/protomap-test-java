package com.acme.finance.investor.nav.recorditem;

import java.util.List;

/** A rule a manual nav record must pass. Check returns its problems, or none. */
public interface ManualNavRecordRule {
    List<String> check(ManualNavRecord item);
}
