package com.acme.finance.spendctl.policybreach.batch;

import com.acme.finance.kit.text.Text;

/** One policy breach entry, with what the planners need to act on it. */
public final class PolicyBreachEntry {
    private final String code;
    private final String title;
    private int revision;
    private final double threshold;
    private final int priority;
    private String locale;
    private String label;
    private PolicyBreachEntryStatus status;

    public PolicyBreachEntry(
            String code,
            String title,
            int revision,
            double threshold,
            int priority,
            String locale,
            String label,
            PolicyBreachEntryStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.threshold = threshold;
        this.priority = priority;
        this.locale = locale;
        this.label = label;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getPriority() {
        return priority;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public PolicyBreachEntryStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachEntryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PolicyBreachEntryStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PolicyBreachEntryStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == PolicyBreachEntryStatus.REOPENED || next == PolicyBreachEntryStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == PolicyBreachEntryStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedTotal() {
        return Math.round(threshold * (double) revision * 100.0) / 100.0;
    }

    public PolicyBreachEntry copy() {
        return new PolicyBreachEntry(code, title, revision, threshold, priority, locale, label, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
