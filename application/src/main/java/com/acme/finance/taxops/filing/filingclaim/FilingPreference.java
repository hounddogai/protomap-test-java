package com.acme.finance.taxops.filing.filingclaim;

import com.acme.finance.kit.text.Text;

/** A filing preference. Its code is unique within a tenant. */
public final class FilingPreference {
    private final String code;
    private String name;
    private double weight;
    private final int graceDays;
    private int priority;
    private FilingPreferenceStatus status;

    public FilingPreference(
            String code,
            String name,
            double weight,
            int graceDays,
            int priority,
            FilingPreferenceStatus status) {
        this.code = code;
        this.name = name;
        this.weight = weight;
        this.graceDays = graceDays;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public FilingPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(FilingPreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FilingPreferenceStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == FilingPreferenceStatus.GRANTED || next == FilingPreferenceStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FilingPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedTotal() {
        return Math.round(((double) graceDays + weight) * 100.0) / 100.0;
    }

    public FilingPreference copy() {
        return new FilingPreference(code, name, weight, graceDays, priority, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
