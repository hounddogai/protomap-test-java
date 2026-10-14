package com.acme.finance.investor.fund.preference;

import com.acme.finance.kit.text.Text;

/** One fallback fund preference, with what the planners need to act on it. */
public final class FallbackFundPreference {
    private final String code;
    private String label;
    private final double ratio;
    private String description;
    private String ownerId;
    private final int capacity;
    private FallbackFundPreferenceStatus status;

    public FallbackFundPreference(
            String code,
            String label,
            double ratio,
            String description,
            String ownerId,
            int capacity,
            FallbackFundPreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.ratio = ratio;
        this.description = description;
        this.ownerId = ownerId;
        this.capacity = capacity;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public int getCapacity() {
        return capacity;
    }

    public FallbackFundPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackFundPreferenceStatus status) {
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

    public boolean canMoveTo(FallbackFundPreferenceStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == FallbackFundPreferenceStatus.FAILED;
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
                return next == FallbackFundPreferenceStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(FallbackFundPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback fund preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedValue() {
        return Math.round(ratio * (double) capacity * 100.0) / 100.0;
    }

    public FallbackFundPreference copy() {
        return new FallbackFundPreference(code, label, ratio, description, ownerId, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
