package com.acme.finance.leasing.rightofuse.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseAssignmentViews {
    private RightOfUseAssignmentViews() {}

    public static RightOfUseAssignmentView toRightOfUseAssignmentView(RightOfUseAssignment item) {
        return new RightOfUseAssignmentView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getLimit()),
                item.getSummary(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getSource(),
                Text.truncate(item.getNotes(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUseAssignmentView> toRightOfUseAssignmentViews(List<RightOfUseAssignment> items) {
        List<RightOfUseAssignmentView> views = new ArrayList<>();
        for (RightOfUseAssignment item : items) {
            views.add(toRightOfUseAssignmentView(item));
        }
        return views;
    }

    public static double sumRightOfUseAssignmentView(RightOfUseAssignmentView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedLimit = Integer.parseInt(view.limitText());
        double parsedMargin = Double.parseDouble(view.margin());
        return (double) parsedSequence + (double) parsedLimit + parsedMargin;
    }
}
