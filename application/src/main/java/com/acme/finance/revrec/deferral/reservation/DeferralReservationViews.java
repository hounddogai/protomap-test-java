package com.acme.finance.revrec.deferral.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralReservationViews {
    private DeferralReservationViews() {}

    public static DeferralReservationView toDeferralReservationView(DeferralReservation item) {
        return new DeferralReservationView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getEndsAt()),
                Text.truncate(item.getChecksum(), 64),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getStartsAt()),
                item.getCounterparty(),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DeferralReservationView> toDeferralReservationViews(List<DeferralReservation> items) {
        List<DeferralReservationView> views = new ArrayList<>();
        for (DeferralReservation item : items) {
            views.add(toDeferralReservationView(item));
        }
        return views;
    }

    public static double sumDeferralReservationView(DeferralReservationView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        return (double) parsedEndsAt + parsedAmount + parsedApprovalLimit;
    }
}
