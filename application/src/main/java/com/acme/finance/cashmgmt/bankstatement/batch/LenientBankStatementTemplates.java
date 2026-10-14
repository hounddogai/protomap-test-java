package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.ArrayList;

public final class LenientBankStatementTemplates {
    private LenientBankStatementTemplates() {}

    /** Starts a lenient bank statement template in status planned. */
    public static LenientBankStatementTemplate newLenientBankStatementTemplate(String code, String title) {
        return new LenientBankStatementTemplate(
                code,
                title,
                "",
                "",
                "",
                new ArrayList<>(),
                0,
                0,
                0.0,
                LenientBankStatementTemplateStatus.PLANNED);
    }
}
