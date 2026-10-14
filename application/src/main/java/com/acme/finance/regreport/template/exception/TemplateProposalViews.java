package com.acme.finance.regreport.template.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateProposalViews {
    private TemplateProposalViews() {}

    public static TemplateProposalView toTemplateProposalView(TemplateProposal item) {
        return new TemplateProposalView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getStartsAt()),
                Text.truncate(item.getNotes(), 120),
                Text.truncate(item.getCounterparty(), 64),
                item.getSource(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplateProposalView> toTemplateProposalViews(List<TemplateProposal> items) {
        List<TemplateProposalView> views = new ArrayList<>();
        for (TemplateProposal item : items) {
            views.add(toTemplateProposalView(item));
        }
        return views;
    }

    public static double sumTemplateProposalView(TemplateProposalView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedMargin = Double.parseDouble(view.margin());
        return (double) parsedWindowDays + (double) parsedCapacity + parsedMargin;
    }
}
