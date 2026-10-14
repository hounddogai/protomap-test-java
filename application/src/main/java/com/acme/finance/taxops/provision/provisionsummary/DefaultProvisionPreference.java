package com.acme.finance.taxops.provision.provisionsummary;

import com.acme.finance.kit.text.Text;

/** The record of a default provision preference and its current status. */
public final class DefaultProvisionPreference {
    private String code;
    private String name;
    private int endsAt;
    private int durationMinutes;
    private int createdAt;
    private double budget;
    private final double fxRate;
    private DefaultProvisionPreferenceStatus status;

    public DefaultProvisionPreference(
            String code,
            String name,
            int endsAt,
            int durationMinutes,
            int createdAt,
            double budget,
            double fxRate,
            DefaultProvisionPreferenceStatus status) {
        this.code = code;
        this.name = name;
        this.endsAt = endsAt;
        this.durationMinutes = durationMinutes;
        this.createdAt = createdAt;
        this.budget = budget;
        this.fxRate = fxRate;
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

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public double getFxRate() {
        return fxRate;
    }

    public DefaultProvisionPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultProvisionPreferenceStatus status) {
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

    public boolean canMoveTo(DefaultProvisionPreferenceStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == DefaultProvisionPreferenceStatus.ACTIVE || next == DefaultProvisionPreferenceStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == DefaultProvisionPreferenceStatus.ACTIVE || next == DefaultProvisionPreferenceStatus.CLOSED;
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
                return next == DefaultProvisionPreferenceStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(DefaultProvisionPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default provision preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedVolume() {
        return Math.round(((double) durationMinutes - (double) createdAt) * 100.0) / 100.0;
    }

    public DefaultProvisionPreference copy() {
        return new DefaultProvisionPreference(code, name, endsAt, durationMinutes, createdAt, budget, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
