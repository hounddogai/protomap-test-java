package com.acme.finance.fpna.variance.variancethreshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedVarianceItemViews {
    private CappedVarianceItemViews() {}

    public static CappedVarianceItemView toCappedVarianceItemView(CappedVarianceItem item) {
        return new CappedVarianceItemView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getName(), 80),
                item.getInvoiceRef(),
                item.getCountry(),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getContactEmail(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedVarianceItemView> toCappedVarianceItemViews(List<CappedVarianceItem> items) {
        List<CappedVarianceItemView> views = new ArrayList<>();
        for (CappedVarianceItem item : items) {
            views.add(toCappedVarianceItemView(item));
        }
        return views;
    }

    public static double sumCappedVarianceItemView(CappedVarianceItemView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        return (double) parsedVersion + (double) parsedAttempts + parsedInterestRate;
    }
}
