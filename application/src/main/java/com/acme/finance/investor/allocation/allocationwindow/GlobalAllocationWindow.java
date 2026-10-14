package com.acme.finance.investor.allocation.allocationwindow;

import com.acme.finance.kit.text.Text;

/** A global allocation window as the allocation team keeps it. */
public final class GlobalAllocationWindow {
    private String code;
    private final String label;
    private double maximum;
    private String locale;
    private final double threshold;
    private final String title;
    private final String notes;
    private GlobalAllocationWindowStatus status;

    public GlobalAllocationWindow(
            String code,
            String label,
            double maximum,
            String locale,
            double threshold,
            String title,
            String notes,
            GlobalAllocationWindowStatus status) {
        this.code = code;
        this.label = label;
        this.maximum = maximum;
        this.locale = locale;
        this.threshold = threshold;
        this.title = title;
        this.notes = notes;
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

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getTitle() {
        return title;
    }

    public String getNotes() {
        return notes;
    }

    public GlobalAllocationWindowStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalAllocationWindowStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalAllocationWindowStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == GlobalAllocationWindowStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(GlobalAllocationWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global allocation window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedLoad() {
        return Math.round((maximum + threshold) * 100.0) / 100.0;
    }

    public GlobalAllocationWindow copy() {
        return new GlobalAllocationWindow(code, label, maximum, locale, threshold, title, notes, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
