package com.acme.finance.regreport.template.summary;

public final class TemplateReservations {
    private TemplateReservations() {}

    /** Starts a template reservation in status requested. */
    public static TemplateReservation newTemplateReservation(String code, String title) {
        return new TemplateReservation(code, title, 0.0, 0, "", "", 0.0, 0.0, TemplateReservationStatus.REQUESTED);
    }
}
