package com.acme.finance.closeops.periodclose.rule;

import com.acme.finance.kit.text.Text;

/** A period close notice. Its code is unique within a tenant. */
public final class PeriodCloseNotice {
    private final String code;
    private String name;
    private final int bookingDate;
    private final String reviewer;
    private int durationMinutes;
    private String label;
    private PeriodCloseNoticeStatus status;

    public PeriodCloseNotice(
            String code,
            String name,
            int bookingDate,
            String reviewer,
            int durationMinutes,
            String label,
            PeriodCloseNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.bookingDate = bookingDate;
        this.reviewer = reviewer;
        this.durationMinutes = durationMinutes;
        this.label = label;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public PeriodCloseNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseNoticeStatus status) {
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

    public boolean canMoveTo(PeriodCloseNoticeStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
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
                return next == PeriodCloseNoticeStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "period close notice", code);
    }

    public double projectedLoad() {
        return Math.round(((double) durationMinutes + (double) bookingDate) * 100.0) / 100.0;
    }

    public PeriodCloseNotice copy() {
        return new PeriodCloseNotice(code, name, bookingDate, reviewer, durationMinutes, label, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
