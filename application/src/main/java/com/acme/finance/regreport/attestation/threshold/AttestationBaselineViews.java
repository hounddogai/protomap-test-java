package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationBaselineViews {
    private AttestationBaselineViews() {}

    public static AttestationBaselineView toAttestationBaselineView(AttestationBaseline item) {
        return new AttestationBaselineView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getStartsAt()),
                item.getLedgerCode(),
                item.getTitle(),
                Text.truncate(item.getRegion(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AttestationBaselineView> toAttestationBaselineViews(List<AttestationBaseline> items) {
        List<AttestationBaselineView> views = new ArrayList<>();
        for (AttestationBaseline item : items) {
            views.add(toAttestationBaselineView(item));
        }
        return views;
    }

    public static double sumAttestationBaselineView(AttestationBaselineView view) {
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return parsedFxRate + (double) parsedWindowDays + (double) parsedStartsAt;
    }
}
