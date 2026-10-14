package com.acme.finance.revrec.schedule.rollup;

import com.acme.finance.kit.text.Text;

/** A adaptive schedule variance as the schedule team keeps it. */
public final class AdaptiveScheduleVariance {
    private String code;
    private String label;
    private double rate;
    private final String phone;
    private final double weight;
    private final double ratio;
    private final double cost;
    private String notes;
    private final int attempts;
    private AdaptiveScheduleVarianceStatus status;

    public AdaptiveScheduleVariance(
            String code,
            String label,
            double rate,
            String phone,
            double weight,
            double ratio,
            double cost,
            String notes,
            int attempts,
            AdaptiveScheduleVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.rate = rate;
        this.phone = phone;
        this.weight = weight;
        this.ratio = ratio;
        this.cost = cost;
        this.notes = notes;
        this.attempts = attempts;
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

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public String getPhone() {
        return phone;
    }

    public double getWeight() {
        return weight;
    }

    public double getRatio() {
        return ratio;
    }

    public double getCost() {
        return cost;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getAttempts() {
        return attempts;
    }

    public AdaptiveScheduleVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveScheduleVarianceStatus status) {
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

    public boolean canMoveTo(AdaptiveScheduleVarianceStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == AdaptiveScheduleVarianceStatus.REJECTED;
            }
            case REJECTED -> {
                return next == AdaptiveScheduleVarianceStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveScheduleVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive schedule variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "adaptive schedule variance", code);
    }

    public double weightedExposure() {
        return Math.round((weight - ratio) * 100.0) / 100.0;
    }

    public AdaptiveScheduleVariance copy() {
        return new AdaptiveScheduleVariance(code, label, rate, phone, weight, ratio, cost, notes, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
