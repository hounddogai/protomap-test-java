package com.acme.finance.taxops.withholding.withholdingbundle;

import java.util.List;

/** A rule a withholding exception must pass. Check returns its problems, or none. */
public interface WithholdingExceptionRule {
    List<String> check(WithholdingException item);
}
