package com.acme.finance.regreport.attestation.schedule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationScheduleViews {
    private AttestationScheduleViews() {}

    public static AttestationScheduleView toAttestationScheduleView(AttestationSchedule item) {
        return new AttestationScheduleView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AttestationScheduleView> toAttestationScheduleViews(List<AttestationSchedule> items) {
        List<AttestationScheduleView> views = new ArrayList<>();
        for (AttestationSchedule item : items) {
            views.add(toAttestationScheduleView(item));
        }
        return views;
    }

    public static double sumAttestationScheduleView(AttestationScheduleView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedCapacity + (double) parsedWindowDays + parsedThreshold;
    }
}
