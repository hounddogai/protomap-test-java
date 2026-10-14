package com.acme.finance.fpna.headcountplan.batch;

import com.acme.finance.kit.text.Text;

/** The record of a headcount plan estimate and its current status. */
public final class HeadcountPlanEstimate {
    private final String code;
    private final String label;
    private final int graceDays;
    private final String entityCode;
    private final int bookingDate;
    private final double ceiling;
    private final String channel;
    private int startsAt;
    private HeadcountPlanEstimateStatus status;

    public HeadcountPlanEstimate(
            String code,
            String label,
            int graceDays,
            String entityCode,
            int bookingDate,
            double ceiling,
            String channel,
            int startsAt,
            HeadcountPlanEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.graceDays = graceDays;
        this.entityCode = entityCode;
        this.bookingDate = bookingDate;
        this.ceiling = ceiling;
        this.channel = channel;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getChannel() {
        return channel;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public HeadcountPlanEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanEstimateStatus status) {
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

    public boolean canMoveTo(HeadcountPlanEstimateStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == HeadcountPlanEstimateStatus.RUNNING;
            }
            case RUNNING -> {
                return next == HeadcountPlanEstimateStatus.DONE || next == HeadcountPlanEstimateStatus.FAILED;
            }
            case DONE -> {
                return next == HeadcountPlanEstimateStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "headcount plan estimate", code);
    }

    public double projectedLoad() {
        return Math.round(((double) graceDays + (double) startsAt) * 100.0) / 100.0;
    }

    public HeadcountPlanEstimate copy() {
        return new HeadcountPlanEstimate(
                code,
                label,
                graceDays,
                entityCode,
                bookingDate,
                ceiling,
                channel,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
