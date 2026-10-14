package com.acme.finance.regreport.validation.budget;

import com.acme.finance.kit.text.Text;

/** A legacy validation threshold as the validation team keeps it. */
public final class LegacyValidationThreshold {
    private String code;
    private final String label;
    private final boolean pinned;
    private String glAccount;
    private final double threshold;
    private final double minimum;
    private final int capacity;
    private int startsAt;
    private final double rate;
    private final int retries;
    private LegacyValidationThresholdStatus status;

    public LegacyValidationThreshold(
            String code,
            String label,
            boolean pinned,
            String glAccount,
            double threshold,
            double minimum,
            int capacity,
            int startsAt,
            double rate,
            int retries,
            LegacyValidationThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.pinned = pinned;
        this.glAccount = glAccount;
        this.threshold = threshold;
        this.minimum = minimum;
        this.capacity = capacity;
        this.startsAt = startsAt;
        this.rate = rate;
        this.retries = retries;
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

    public boolean isPinned() {
        return pinned;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getRate() {
        return rate;
    }

    public int getRetries() {
        return retries;
    }

    public LegacyValidationThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyValidationThresholdStatus status) {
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

    public boolean canMoveTo(LegacyValidationThresholdStatus next) {
        switch (status) {
            case OPEN -> {
                return next == LegacyValidationThresholdStatus.IN_REVIEW || next == LegacyValidationThresholdStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == LegacyValidationThresholdStatus.REOPENED;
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
                return next == LegacyValidationThresholdStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(LegacyValidationThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy validation threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedTotal() {
        return Math.round((rate - (double) retries) * 100.0) / 100.0;
    }

    public LegacyValidationThreshold copy() {
        return new LegacyValidationThreshold(
                code,
                label,
                pinned,
                glAccount,
                threshold,
                minimum,
                capacity,
                startsAt,
                rate,
                retries,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
