package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.text.Text;

/** A strict renewal schedule as the renewal team keeps it. */
public final class StrictRenewalSchedule {
    private String code;
    private String label;
    private final int limit;
    private int startsAt;
    private String entityCode;
    private final double discount;
    private StrictRenewalScheduleStatus status;

    public StrictRenewalSchedule(
            String code,
            String label,
            int limit,
            int startsAt,
            String entityCode,
            double discount,
            StrictRenewalScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.limit = limit;
        this.startsAt = startsAt;
        this.entityCode = entityCode;
        this.discount = discount;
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

    public int getLimit() {
        return limit;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public double getDiscount() {
        return discount;
    }

    public StrictRenewalScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(StrictRenewalScheduleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictRenewalScheduleStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == StrictRenewalScheduleStatus.DRAINING;
            }
            case READY -> {
                return next == StrictRenewalScheduleStatus.DRAINING;
            }
            case DRAINING -> {
                return next == StrictRenewalScheduleStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(StrictRenewalScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict renewal schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netValue() {
        return Math.round((discount + (double) limit) * 100.0) / 100.0;
    }

    public StrictRenewalSchedule copy() {
        return new StrictRenewalSchedule(code, label, limit, startsAt, entityCode, discount, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
