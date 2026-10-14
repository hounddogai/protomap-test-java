package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.text.Text;

/** One capped deferral template, with what the planners need to act on it. */
public final class CappedDeferralTemplate {
    private String code;
    private final String name;
    private double approvalLimit;
    private final int sequence;
    private int attempts;
    private String summary;
    private final int capacity;
    private final double maximum;
    private String entityCode;
    private int expiresAt;
    private CappedDeferralTemplateStatus status;

    public CappedDeferralTemplate(
            String code,
            String name,
            double approvalLimit,
            int sequence,
            int attempts,
            String summary,
            int capacity,
            double maximum,
            String entityCode,
            int expiresAt,
            CappedDeferralTemplateStatus status) {
        this.code = code;
        this.name = name;
        this.approvalLimit = approvalLimit;
        this.sequence = sequence;
        this.attempts = attempts;
        this.summary = summary;
        this.capacity = capacity;
        this.maximum = maximum;
        this.entityCode = entityCode;
        this.expiresAt = expiresAt;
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

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public int getSequence() {
        return sequence;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public CappedDeferralTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(CappedDeferralTemplateStatus status) {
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

    public boolean canMoveTo(CappedDeferralTemplateStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == CappedDeferralTemplateStatus.SUSPENDED;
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

    public void moveTo(CappedDeferralTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped deferral template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "capped deferral template", code);
    }

    public double adjustedExposure() {
        return Math.round(((double) expiresAt - (double) capacity) * 100.0) / 100.0;
    }

    public CappedDeferralTemplate copy() {
        return new CappedDeferralTemplate(
                code,
                name,
                approvalLimit,
                sequence,
                attempts,
                summary,
                capacity,
                maximum,
                entityCode,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
