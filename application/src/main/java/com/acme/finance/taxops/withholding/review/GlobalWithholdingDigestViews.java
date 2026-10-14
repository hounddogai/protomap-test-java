package com.acme.finance.taxops.withholding.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalWithholdingDigestViews {
    private GlobalWithholdingDigestViews() {}

    public static GlobalWithholdingDigestView toGlobalWithholdingDigestView(GlobalWithholdingDigest item) {
        return new GlobalWithholdingDigestView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getFiscalPeriod(),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalWithholdingDigestView> toGlobalWithholdingDigestViews(List<GlobalWithholdingDigest> items) {
        List<GlobalWithholdingDigestView> views = new ArrayList<>();
        for (GlobalWithholdingDigest item : items) {
            views.add(toGlobalWithholdingDigestView(item));
        }
        return views;
    }

    public static double sumGlobalWithholdingDigestView(GlobalWithholdingDigestView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        return parsedMinimum;
    }
}
