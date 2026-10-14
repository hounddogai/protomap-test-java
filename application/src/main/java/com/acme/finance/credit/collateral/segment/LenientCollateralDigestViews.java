package com.acme.finance.credit.collateral.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientCollateralDigestViews {
    private LenientCollateralDigestViews() {}

    public static LenientCollateralDigestView toLenientCollateralDigestView(LenientCollateralDigest item) {
        return new LenientCollateralDigestView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                item.getTimezone(),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getExternalRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientCollateralDigestView> toLenientCollateralDigestViews(List<LenientCollateralDigest> items) {
        List<LenientCollateralDigestView> views = new ArrayList<>();
        for (LenientCollateralDigest item : items) {
            views.add(toLenientCollateralDigestView(item));
        }
        return views;
    }

    public static double sumLenientCollateralDigestView(LenientCollateralDigestView view) {
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return (double) parsedValueDate + parsedPrincipal;
    }
}
