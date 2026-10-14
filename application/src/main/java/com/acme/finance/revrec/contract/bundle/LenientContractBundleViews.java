package com.acme.finance.revrec.contract.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientContractBundleViews {
    private LenientContractBundleViews() {}

    public static LenientContractBundleView toLenientContractBundleView(LenientContractBundle item) {
        return new LenientContractBundleView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Text.truncate(item.getLedgerCode(), 64),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientContractBundleView> toLenientContractBundleViews(List<LenientContractBundle> items) {
        List<LenientContractBundleView> views = new ArrayList<>();
        for (LenientContractBundle item : items) {
            views.add(toLenientContractBundleView(item));
        }
        return views;
    }

    public static double sumLenientContractBundleView(LenientContractBundleView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        return parsedMargin;
    }
}
