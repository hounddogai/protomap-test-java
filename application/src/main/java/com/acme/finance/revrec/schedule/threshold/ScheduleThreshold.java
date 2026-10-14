package com.acme.finance.revrec.schedule.threshold;

import com.acme.finance.kit.text.Text;

/** One schedule threshold, with what the planners need to act on it. */
public final class ScheduleThreshold {
    private final String code;
    private final String title;
    private final double rate;
    private final boolean active;
    private final int graceDays;
    private final double approvalLimit;
    private final String checksum;
    private final int limit;
    private final String name;
    private final String phone;
    private ScheduleThresholdStatus status;

    public ScheduleThreshold(
            String code,
            String title,
            double rate,
            boolean active,
            int graceDays,
            double approvalLimit,
            String checksum,
            int limit,
            String name,
            String phone,
            ScheduleThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.rate = rate;
        this.active = active;
        this.graceDays = graceDays;
        this.approvalLimit = approvalLimit;
        this.checksum = checksum;
        this.limit = limit;
        this.name = name;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getRate() {
        return rate;
    }

    public boolean isActive() {
        return active;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getLimit() {
        return limit;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public ScheduleThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleThresholdStatus status) {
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

    public boolean canMoveTo(ScheduleThresholdStatus next) {
        switch (status) {
            case NEW -> {
                return next == ScheduleThresholdStatus.FAILED;
            }
            case QUEUED -> {
                return next == ScheduleThresholdStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == ScheduleThresholdStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ScheduleThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveValue() {
        return Math.round((double) limit * approvalLimit * 100.0) / 100.0;
    }

    public ScheduleThreshold copy() {
        return new ScheduleThreshold(
                code,
                title,
                rate,
                active,
                graceDays,
                approvalLimit,
                checksum,
                limit,
                name,
                phone,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
