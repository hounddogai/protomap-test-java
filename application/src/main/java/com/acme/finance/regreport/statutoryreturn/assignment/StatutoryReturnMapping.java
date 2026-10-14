package com.acme.finance.regreport.statutoryreturn.assignment;

import com.acme.finance.kit.text.Text;

/** The record of a statutory return mapping and its current status. */
public final class StatutoryReturnMapping {
    private final String code;
    private String label;
    private final double ratio;
    private final double amount;
    private final double rate;
    private String timezone;
    private final boolean visible;
    private StatutoryReturnMappingStatus status;

    public StatutoryReturnMapping(
            String code,
            String label,
            double ratio,
            double amount,
            double rate,
            String timezone,
            boolean visible,
            StatutoryReturnMappingStatus status) {
        this.code = code;
        this.label = label;
        this.ratio = ratio;
        this.amount = amount;
        this.rate = rate;
        this.timezone = timezone;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getRatio() {
        return ratio;
    }

    public double getAmount() {
        return amount;
    }

    public double getRate() {
        return rate;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public boolean isVisible() {
        return visible;
    }

    public StatutoryReturnMappingStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnMappingStatus status) {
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

    public boolean canMoveTo(StatutoryReturnMappingStatus next) {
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
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == StatutoryReturnMappingStatus.STOPPED;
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

    public void moveTo(StatutoryReturnMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedValue() {
        return Math.round((ratio - amount) * 100.0) / 100.0;
    }

    public StatutoryReturnMapping copy() {
        return new StatutoryReturnMapping(code, label, ratio, amount, rate, timezone, visible, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
