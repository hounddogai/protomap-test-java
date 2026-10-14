package com.acme.finance.spendctl.policybreach.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredPolicyBreachReservationViews {
    private TieredPolicyBreachReservationViews() {}

    public static TieredPolicyBreachReservationView toTieredPolicyBreachReservationView(TieredPolicyBreachReservation item) {
        return new TieredPolicyBreachReservationView(
                item.getCode(),
                item.getLabel(),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getChecksum(), 64),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getPriority()),
                Text.truncate(item.getPhone(), 120),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredPolicyBreachReservationView> toTieredPolicyBreachReservationViews(List<TieredPolicyBreachReservation> items) {
        List<TieredPolicyBreachReservationView> views = new ArrayList<>();
        for (TieredPolicyBreachReservation item : items) {
            views.add(toTieredPolicyBreachReservationView(item));
        }
        return views;
    }

    public static double sumTieredPolicyBreachReservationView(TieredPolicyBreachReservationView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedRevision = Integer.parseInt(view.revisionText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return parsedPrincipal + (double) parsedRevision + (double) parsedEndsAt;
    }
}
