package com.acme.finance.revrec.contract.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientContractSegmentViews {
    private LenientContractSegmentViews() {}

    public static LenientContractSegmentView toLenientContractSegmentView(LenientContractSegment item) {
        return new LenientContractSegmentView(
                item.getCode(),
                item.getTitle(),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Text.truncate(item.getInvoiceRef(), 120),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientContractSegmentView> toLenientContractSegmentViews(List<LenientContractSegment> items) {
        List<LenientContractSegmentView> views = new ArrayList<>();
        for (LenientContractSegment item : items) {
            views.add(toLenientContractSegmentView(item));
        }
        return views;
    }

    public static double sumLenientContractSegmentView(LenientContractSegmentView view) {
        double parsedWeight = Double.parseDouble(view.weightText());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedLimit = Integer.parseInt(view.limit());
        return parsedWeight + (double) parsedValueDate + (double) parsedLimit;
    }
}
