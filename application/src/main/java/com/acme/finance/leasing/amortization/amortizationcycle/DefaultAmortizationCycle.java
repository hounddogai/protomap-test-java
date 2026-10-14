package com.acme.finance.leasing.amortization.amortizationcycle;

import com.acme.finance.kit.text.Text;

/** The record of a default amortization cycle and its current status. */
public final class DefaultAmortizationCycle {
    private String code;
    private String name;
    private final String phone;
    private final String timezone;
    private final double score;
    private double minimum;
    private final String region;
    private final double maximum;
    private DefaultAmortizationCycleStatus status;

    public DefaultAmortizationCycle(
            String code,
            String name,
            String phone,
            String timezone,
            double score,
            double minimum,
            String region,
            double maximum,
            DefaultAmortizationCycleStatus status) {
        this.code = code;
        this.name = name;
        this.phone = phone;
        this.timezone = timezone;
        this.score = score;
        this.minimum = minimum;
        this.region = region;
        this.maximum = maximum;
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

    public String getPhone() {
        return phone;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getScore() {
        return score;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public String getRegion() {
        return region;
    }

    public double getMaximum() {
        return maximum;
    }

    public DefaultAmortizationCycleStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultAmortizationCycleStatus status) {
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

    public boolean canMoveTo(DefaultAmortizationCycleStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == DefaultAmortizationCycleStatus.READY;
            }
            case READY -> {
                return next == DefaultAmortizationCycleStatus.DRAINING;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DefaultAmortizationCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default amortization cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveVolume() {
        return Math.round((minimum + score) * 100.0) / 100.0;
    }

    public DefaultAmortizationCycle copy() {
        return new DefaultAmortizationCycle(code, name, phone, timezone, score, minimum, region, maximum, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
