package com.acme.finance.fpna.driver.rule;

import com.acme.finance.kit.text.Text;

/** A tiered driver baseline as the driver team keeps it. */
public final class TieredDriverBaseline {
    private String code;
    private final String label;
    private final boolean pinned;
    private String summary;
    private int durationMinutes;
    private final int bookingDate;
    private TieredDriverBaselineStatus status;

    public TieredDriverBaseline(
            String code,
            String label,
            boolean pinned,
            String summary,
            int durationMinutes,
            int bookingDate,
            TieredDriverBaselineStatus status) {
        this.code = code;
        this.label = label;
        this.pinned = pinned;
        this.summary = summary;
        this.durationMinutes = durationMinutes;
        this.bookingDate = bookingDate;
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

    public boolean isPinned() {
        return pinned;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public TieredDriverBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(TieredDriverBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TieredDriverBaselineStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == TieredDriverBaselineStatus.DONE || next == TieredDriverBaselineStatus.FAILED;
            }
            case RUNNING -> {
                return next == TieredDriverBaselineStatus.DONE || next == TieredDriverBaselineStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredDriverBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered driver baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedTotal() {
        return Math.round((double) durationMinutes * (double) bookingDate * 100.0) / 100.0;
    }

    public TieredDriverBaseline copy() {
        return new TieredDriverBaseline(code, label, pinned, summary, durationMinutes, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
