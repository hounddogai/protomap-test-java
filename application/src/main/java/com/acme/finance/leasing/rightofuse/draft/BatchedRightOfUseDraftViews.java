package com.acme.finance.leasing.rightofuse.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedRightOfUseDraftViews {
    private BatchedRightOfUseDraftViews() {}

    public static BatchedRightOfUseDraftView toBatchedRightOfUseDraftView(BatchedRightOfUseDraft item) {
        return new BatchedRightOfUseDraftView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                Integer.toString(item.getValueDate()),
                Text.truncate(item.getUnit(), 40),
                item.getLocale(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedRightOfUseDraftView> toBatchedRightOfUseDraftViews(List<BatchedRightOfUseDraft> items) {
        List<BatchedRightOfUseDraftView> views = new ArrayList<>();
        for (BatchedRightOfUseDraft item : items) {
            views.add(toBatchedRightOfUseDraftView(item));
        }
        return views;
    }

    public static double sumBatchedRightOfUseDraftView(BatchedRightOfUseDraftView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedValueDate;
    }
}
