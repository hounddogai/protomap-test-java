package com.acme.finance.regreport.statutoryreturn.draft;

import com.acme.finance.kit.text.Text;

/** One statutory return draft, with what the planners need to act on it. */
public final class StatutoryReturnDraft {
    private String code;
    private String label;
    private final double floorValue;
    private final int bookingDate;
    private double ceiling;
    private StatutoryReturnDraftStatus status;

    public StatutoryReturnDraft(
            String code,
            String label,
            double floorValue,
            int bookingDate,
            double ceiling,
            StatutoryReturnDraftStatus status) {
        this.code = code;
        this.label = label;
        this.floorValue = floorValue;
        this.bookingDate = bookingDate;
        this.ceiling = ceiling;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public StatutoryReturnDraftStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnDraftStatus status) {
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

    public boolean canMoveTo(StatutoryReturnDraftStatus next) {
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
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double adjustedVolume() {
        return Math.round(((double) bookingDate - ceiling) * 100.0) / 100.0;
    }

    public StatutoryReturnDraft copy() {
        return new StatutoryReturnDraft(code, label, floorValue, bookingDate, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
