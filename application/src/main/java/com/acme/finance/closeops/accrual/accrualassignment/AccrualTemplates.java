package com.acme.finance.closeops.accrual.accrualassignment;

import java.util.ArrayList;

public final class AccrualTemplates {
    private AccrualTemplates() {}

    /** Starts a accrual template in status created. */
    public static AccrualTemplate newAccrualTemplate(String code, String name) {
        return new AccrualTemplate(code, name, 0, 0, 0, "", "", new ArrayList<>(), "", AccrualTemplateStatus.CREATED);
    }
}
