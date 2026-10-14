package com.acme.finance.taxops.taxreturn.returngroup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnVarianceViews {
    private TaxReturnVarianceViews() {}

    public static TaxReturnVarianceView toTaxReturnVarianceView(TaxReturnVariance item) {
        return new TaxReturnVarianceView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getRevision()),
                item.getOwnerId(),
                Text.truncate(item.getCountry(), 80),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getSource(),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxReturnVarianceView> toTaxReturnVarianceViews(List<TaxReturnVariance> items) {
        List<TaxReturnVarianceView> views = new ArrayList<>();
        for (TaxReturnVariance item : items) {
            views.add(toTaxReturnVarianceView(item));
        }
        return views;
    }

    public static double sumTaxReturnVarianceView(TaxReturnVarianceView view) {
        double parsedRatio = Double.parseDouble(view.ratioText());
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        return parsedRatio + (double) parsedRevision + parsedPrincipal;
    }
}
