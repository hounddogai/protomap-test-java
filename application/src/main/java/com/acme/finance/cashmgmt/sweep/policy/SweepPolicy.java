package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.text.Text;

/** The record of a sweep policy and its current status. */
public final class SweepPolicy {
    private String code;
    private final String label;
    private final String entityCode;
    private int durationMinutes;
    private final String contactEmail;
    private int expiresAt;
    private int valueDate;
    private final double ceiling;
    private SweepPolicyStatus status;

    public SweepPolicy(
            String code,
            String label,
            String entityCode,
            int durationMinutes,
            String contactEmail,
            int expiresAt,
            int valueDate,
            double ceiling,
            SweepPolicyStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.durationMinutes = durationMinutes;
        this.contactEmail = contactEmail;
        this.expiresAt = expiresAt;
        this.valueDate = valueDate;
        this.ceiling = ceiling;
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

    public String getEntityCode() {
        return entityCode;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public double getCeiling() {
        return ceiling;
    }

    public SweepPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(SweepPolicyStatus status) {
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

    public boolean canMoveTo(SweepPolicyStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == SweepPolicyStatus.ACTIVE;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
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
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SweepPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netTotal() {
        return Math.round(ceiling * (double) expiresAt * 100.0) / 100.0;
    }

    public SweepPolicy copy() {
        return new SweepPolicy(
                code,
                label,
                entityCode,
                durationMinutes,
                contactEmail,
                expiresAt,
                valueDate,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
