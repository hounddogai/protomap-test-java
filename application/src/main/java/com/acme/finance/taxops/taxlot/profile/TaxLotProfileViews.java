package com.acme.finance.taxops.taxlot.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotProfileViews {
    private TaxLotProfileViews() {}

    public static TaxLotProfileView toTaxLotProfileView(TaxLotProfile item) {
        return new TaxLotProfileView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getExpiresAt()),
                Text.truncate(item.getSource(), 40),
                Text.truncate(item.getExternalRef(), 120),
                Text.truncate(item.getUnit(), 80),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxLotProfileView> toTaxLotProfileViews(List<TaxLotProfile> items) {
        List<TaxLotProfileView> views = new ArrayList<>();
        for (TaxLotProfile item : items) {
            views.add(toTaxLotProfileView(item));
        }
        return views;
    }

    public static double sumTaxLotProfileView(TaxLotProfileView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedRate = Double.parseDouble(view.rateText());
        return (double) parsedEndsAt + parsedAmount + parsedRate;
    }
}
