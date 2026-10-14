package com.acme.finance.revrec.schedule.schedulenotice;

import com.acme.finance.kit.text.Text;

/** One strict schedule notice, with what the planners need to act on it. */
public final class StrictScheduleNotice {
    private final String code;
    private final String title;
    private final String source;
    private final String unit;
    private final String reviewer;
    private final boolean approved;
    private final boolean archived;
    private final boolean active;
    private final int quantity;
    private StrictScheduleNoticeStatus status;

    public StrictScheduleNotice(
            String code,
            String title,
            String source,
            String unit,
            String reviewer,
            boolean approved,
            boolean archived,
            boolean active,
            int quantity,
            StrictScheduleNoticeStatus status) {
        this.code = code;
        this.title = title;
        this.source = source;
        this.unit = unit;
        this.reviewer = reviewer;
        this.approved = approved;
        this.archived = archived;
        this.active = active;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getSource() {
        return source;
    }

    public String getUnit() {
        return unit;
    }

    public String getReviewer() {
        return reviewer;
    }

    public boolean isApproved() {
        return approved;
    }

    public boolean isArchived() {
        return archived;
    }

    public boolean isActive() {
        return active;
    }

    public int getQuantity() {
        return quantity;
    }

    public StrictScheduleNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(StrictScheduleNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictScheduleNoticeStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == StrictScheduleNoticeStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictScheduleNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict schedule notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public StrictScheduleNotice copy() {
        return new StrictScheduleNotice(
                code,
                title,
                source,
                unit,
                reviewer,
                approved,
                archived,
                active,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
