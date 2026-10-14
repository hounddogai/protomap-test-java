package com.acme.finance.regreport.template.templatenotice;

import java.util.ArrayList;

public final class TemplateAgreements {
    private TemplateAgreements() {}

    /** Starts a template agreement in status planned. */
    public static TemplateAgreement newTemplateAgreement(String code, String label) {
        return new TemplateAgreement(code, label, 0, "", 0.0, new ArrayList<>(), TemplateAgreementStatus.PLANNED);
    }
}
