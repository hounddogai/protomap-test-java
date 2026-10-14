package com.acme.finance.fpna.allocation.summary;

import com.acme.finance.kit.text.Text;

/** The record of a seasonal allocation policy and its current status. */
public final class SeasonalAllocationPolicy {
    private String code;
    private String name;
    private int startsAt;
    private double margin;
    private final int sequence;
    private final String timezone;
    private int durationMinutes;
    private SeasonalAllocationPolicyStatus status;

    public SeasonalAllocationPolicy(
            String code,
            String name,
            int startsAt,
            double margin,
            int sequence,
            String timezone,
            int durationMinutes,
            SeasonalAllocationPolicyStatus status) {
        this.code = code;
        this.name = name;
        this.startsAt = startsAt;
        this.margin = margin;
        this.sequence = sequence;
        this.timezone = timezone;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public int getSequence() {
        return sequence;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public SeasonalAllocationPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalAllocationPolicyStatus status) {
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

    public boolean canMoveTo(SeasonalAllocationPolicyStatus next) {
        switch (status) {
            case OPEN -> {
                return next == SeasonalAllocationPolicyStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == SeasonalAllocationPolicyStatus.RESOLVED || next == SeasonalAllocationPolicyStatus.REOPENED;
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
                return next == SeasonalAllocationPolicyStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalAllocationPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal allocation policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "seasonal allocation policy", code);
    }

    public double effectiveExposure() {
        return Math.round(margin * (double) durationMinutes * 100.0) / 100.0;
    }

    public SeasonalAllocationPolicy copy() {
        return new SeasonalAllocationPolicy(code, name, startsAt, margin, sequence, timezone, durationMinutes, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
