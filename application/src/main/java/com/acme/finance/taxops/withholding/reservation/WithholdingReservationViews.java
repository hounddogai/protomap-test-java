package com.acme.finance.taxops.withholding.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingReservationViews {
    private WithholdingReservationViews() {}

    public static WithholdingReservationView toWithholdingReservationView(WithholdingReservation item) {
        return new WithholdingReservationView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getName(), 40),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getBatchSize()),
                item.getNotes(),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WithholdingReservationView> toWithholdingReservationViews(List<WithholdingReservation> items) {
        List<WithholdingReservationView> views = new ArrayList<>();
        for (WithholdingReservation item : items) {
            views.add(toWithholdingReservationView(item));
        }
        return views;
    }

    public static double sumWithholdingReservationView(WithholdingReservationView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedRevision = Integer.parseInt(view.revisionText());
        int parsedLimit = Integer.parseInt(view.limitText());
        return (double) parsedBatchSize + (double) parsedRevision + (double) parsedLimit;
    }
}
