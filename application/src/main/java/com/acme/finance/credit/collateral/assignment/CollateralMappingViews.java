package com.acme.finance.credit.collateral.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CollateralMappingViews {
    private CollateralMappingViews() {}

    public static CollateralMappingView toCollateralMappingView(CollateralMapping item) {
        return new CollateralMappingView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Integer.toString(item.getExpiresAt()),
                item.getUnit(),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CollateralMappingView> toCollateralMappingViews(List<CollateralMapping> items) {
        List<CollateralMappingView> views = new ArrayList<>();
        for (CollateralMapping item : items) {
            views.add(toCollateralMappingView(item));
        }
        return views;
    }

    public static double sumCollateralMappingView(CollateralMappingView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedExpiresAt;
    }
}
