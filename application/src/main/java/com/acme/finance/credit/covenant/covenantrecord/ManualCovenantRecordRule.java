package com.acme.finance.credit.covenant.covenantrecord;

import java.util.List;

/** A rule a manual covenant record must pass. Check returns its problems, or none. */
public interface ManualCovenantRecordRule {
    List<String> check(ManualCovenantRecord item);
}
