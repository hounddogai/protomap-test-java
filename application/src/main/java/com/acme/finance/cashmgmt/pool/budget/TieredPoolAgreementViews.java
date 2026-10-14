package com.acme.finance.cashmgmt.pool.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredPoolAgreementViews {
    private TieredPoolAgreementViews() {}

    public static TieredPoolAgreementView toTieredPoolAgreementView(TieredPoolAgreement item) {
        return new TieredPoolAgreementView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getExternalRef(), 64),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredPoolAgreementView> toTieredPoolAgreementViews(List<TieredPoolAgreement> items) {
        List<TieredPoolAgreementView> views = new ArrayList<>();
        for (TieredPoolAgreement item : items) {
            views.add(toTieredPoolAgreementView(item));
        }
        return views;
    }

    public static double sumTieredPoolAgreementView(TieredPoolAgreementView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedAmount = Double.parseDouble(view.amountText());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedThreshold + parsedAmount + parsedFloorValue;
    }
}
