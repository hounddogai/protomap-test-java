package com.acme.finance.revrec.billing.template;

import java.util.HashMap;

public final class BillingTemplates {
    private BillingTemplates() {}

    /** Starts a billing template in status new. */
    public static BillingTemplate newBillingTemplate(String code, String name) {
        return new BillingTemplate(code, name, new HashMap<>(), "", 0, BillingTemplateStatus.NEW);
    }
}
