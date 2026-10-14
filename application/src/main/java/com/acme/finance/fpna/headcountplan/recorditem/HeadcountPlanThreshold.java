package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.kit.text.Text;

/** The record of a headcount plan threshold and its current status. */
public final class HeadcountPlanThreshold {
    private String code;
    private final String label;
    private final double minimum;
    private final int windowDays;
    private String channel;
    private final String entityCode;
    private final String segment;
    private double maximum;
    private final String counterparty;
    private final String externalRef;
    private int startsAt;
    private HeadcountPlanThresholdStatus status;

    public HeadcountPlanThreshold(
            String code,
            String label,
            double minimum,
            int windowDays,
            String channel,
            String entityCode,
            String segment,
            double maximum,
            String counterparty,
            String externalRef,
            int startsAt,
            HeadcountPlanThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.minimum = minimum;
        this.windowDays = windowDays;
        this.channel = channel;
        this.entityCode = entityCode;
        this.segment = segment;
        this.maximum = maximum;
        this.counterparty = counterparty;
        this.externalRef = externalRef;
        this.startsAt = startsAt;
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

    public double getMinimum() {
        return minimum;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getSegment() {
        return segment;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public HeadcountPlanThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanThresholdStatus status) {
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

    public boolean canMoveTo(HeadcountPlanThresholdStatus next) {
        switch (status) {
            case OPEN -> {
                return next == HeadcountPlanThresholdStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == HeadcountPlanThresholdStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netValue() {
        return Math.round((maximum + minimum) * 100.0) / 100.0;
    }

    public HeadcountPlanThreshold copy() {
        return new HeadcountPlanThreshold(
                code,
                label,
                minimum,
                windowDays,
                channel,
                entityCode,
                segment,
                maximum,
                counterparty,
                externalRef,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
