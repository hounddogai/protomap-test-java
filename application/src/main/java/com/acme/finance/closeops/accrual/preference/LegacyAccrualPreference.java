package com.acme.finance.closeops.accrual.preference;

import com.acme.finance.kit.text.Text;

/** A legacy accrual preference as the accrual team keeps it. */
public final class LegacyAccrualPreference {
    private final String code;
    private String label;
    private int endsAt;
    private final double weight;
    private final String entityCode;
    private final String reviewer;
    private int attempts;
    private final double margin;
    private final String source;
    private final int retries;
    private LegacyAccrualPreferenceStatus status;

    public LegacyAccrualPreference(
            String code,
            String label,
            int endsAt,
            double weight,
            String entityCode,
            String reviewer,
            int attempts,
            double margin,
            String source,
            int retries,
            LegacyAccrualPreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.endsAt = endsAt;
        this.weight = weight;
        this.entityCode = entityCode;
        this.reviewer = reviewer;
        this.attempts = attempts;
        this.margin = margin;
        this.source = source;
        this.retries = retries;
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

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getWeight() {
        return weight;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public double getMargin() {
        return margin;
    }

    public String getSource() {
        return source;
    }

    public int getRetries() {
        return retries;
    }

    public LegacyAccrualPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyAccrualPreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyAccrualPreferenceStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LegacyAccrualPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy accrual preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedLoad() {
        return Math.round(((double) attempts - (double) endsAt) * 100.0) / 100.0;
    }

    public LegacyAccrualPreference copy() {
        return new LegacyAccrualPreference(
                code,
                label,
                endsAt,
                weight,
                entityCode,
                reviewer,
                attempts,
                margin,
                source,
                retries,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
