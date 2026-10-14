package com.acme.finance.regreport.statutoryreturn.template;

public final class StatutoryReturnTemplates {
    private StatutoryReturnTemplates() {}

    /** Starts a statutory return template in status open. */
    public static StatutoryReturnTemplate newStatutoryReturnTemplate(String code, String title) {
        return new StatutoryReturnTemplate(code, title, 0, "", 0, "", 0.0, StatutoryReturnTemplateStatus.OPEN);
    }
}
