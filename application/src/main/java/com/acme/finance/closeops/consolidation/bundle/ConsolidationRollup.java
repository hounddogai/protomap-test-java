package com.acme.finance.closeops.consolidation.bundle;

import com.acme.finance.kit.text.Text;

/** One consolidation rollup, with what the planners need to act on it. */
public final class ConsolidationRollup {
    private String code;
    private final String label;
    private String locale;
    private String title;
    private final String summary;
    private int bookingDate;
    private final boolean approved;
    private final double threshold;
    private final double ceiling;
    private final double fxRate;
    private final int priority;
    private ConsolidationRollupStatus status;

    public ConsolidationRollup(
            String code,
            String label,
            String locale,
            String title,
            String summary,
            int bookingDate,
            boolean approved,
            double threshold,
            double ceiling,
            double fxRate,
            int priority,
            ConsolidationRollupStatus status) {
        this.code = code;
        this.label = label;
        this.locale = locale;
        this.title = title;
        this.summary = summary;
        this.bookingDate = bookingDate;
        this.approved = approved;
        this.threshold = threshold;
        this.ceiling = ceiling;
        this.fxRate = fxRate;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSummary() {
        return summary;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getPriority() {
        return priority;
    }

    public ConsolidationRollupStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationRollupStatus status) {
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

    public boolean canMoveTo(ConsolidationRollupStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == ConsolidationRollupStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == ConsolidationRollupStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveValue() {
        return Math.round(ceiling * (double) bookingDate * 100.0) / 100.0;
    }

    public ConsolidationRollup copy() {
        return new ConsolidationRollup(
                code,
                label,
                locale,
                title,
                summary,
                bookingDate,
                approved,
                threshold,
                ceiling,
                fxRate,
                priority,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
