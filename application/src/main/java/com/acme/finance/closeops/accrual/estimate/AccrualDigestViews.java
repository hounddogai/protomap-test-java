package com.acme.finance.closeops.accrual.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccrualDigestViews {
    private AccrualDigestViews() {}

    public static AccrualDigestView toAccrualDigestView(AccrualDigest item) {
        return new AccrualDigestView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                Text.truncate(item.getCategory(), 64),
                item.getUnit(),
                item.getCountry(),
                Text.truncate(item.getChecksum(), 40),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AccrualDigestView> toAccrualDigestViews(List<AccrualDigest> items) {
        List<AccrualDigestView> views = new ArrayList<>();
        for (AccrualDigest item : items) {
            views.add(toAccrualDigestView(item));
        }
        return views;
    }

    public static double sumAccrualDigestView(AccrualDigestView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return parsedCeiling;
    }
}
