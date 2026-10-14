package com.acme.finance.closeops.consolidation.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingConsolidationAgreementViews {
    private PendingConsolidationAgreementViews() {}

    public static PendingConsolidationAgreementView toPendingConsolidationAgreementView(PendingConsolidationAgreement item) {
        return new PendingConsolidationAgreementView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                item.getContactEmail(),
                Text.truncate(item.getChecksum(), 64),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingConsolidationAgreementView> toPendingConsolidationAgreementViews(List<PendingConsolidationAgreement> items) {
        List<PendingConsolidationAgreementView> views = new ArrayList<>();
        for (PendingConsolidationAgreement item : items) {
            views.add(toPendingConsolidationAgreementView(item));
        }
        return views;
    }

    public static double sumPendingConsolidationAgreementView(PendingConsolidationAgreementView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedMaximum = Double.parseDouble(view.maximumText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedBookingDate + parsedMaximum + (double) parsedDurationMinutes;
    }
}
