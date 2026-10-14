package com.acme.finance.closeops.consolidation.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ConsolidationAgreementViews {
    private ConsolidationAgreementViews() {}

    public static ConsolidationAgreementView toConsolidationAgreementView(ConsolidationAgreement item) {
        return new ConsolidationAgreementView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getCreatedAt()),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getRetries()),
                item.getCategory(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ConsolidationAgreementView> toConsolidationAgreementViews(List<ConsolidationAgreement> items) {
        List<ConsolidationAgreementView> views = new ArrayList<>();
        for (ConsolidationAgreement item : items) {
            views.add(toConsolidationAgreementView(item));
        }
        return views;
    }

    public static double sumConsolidationAgreementView(ConsolidationAgreementView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return (double) parsedDurationMinutes + (double) parsedCreatedAt + parsedFloorValue;
    }
}
