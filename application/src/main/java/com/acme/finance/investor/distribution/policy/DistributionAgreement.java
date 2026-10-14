package com.acme.finance.investor.distribution.policy;

import com.acme.finance.kit.text.Text;

/** One distribution agreement, with what the planners need to act on it. */
public final class DistributionAgreement {
    private String code;
    private String label;
    private String entityCode;
    private final String reviewer;
    private final boolean archived;
    private int limit;
    private final String summary;
    private DistributionAgreementStatus status;

    public DistributionAgreement(
            String code,
            String label,
            String entityCode,
            String reviewer,
            boolean archived,
            int limit,
            String summary,
            DistributionAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.reviewer = reviewer;
        this.archived = archived;
        this.limit = limit;
        this.summary = summary;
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

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getReviewer() {
        return reviewer;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public String getSummary() {
        return summary;
    }

    public DistributionAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionAgreementStatus status) {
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

    public boolean canMoveTo(DistributionAgreementStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == DistributionAgreementStatus.ACTIVE || next == DistributionAgreementStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == DistributionAgreementStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == DistributionAgreementStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(DistributionAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double measuredValue() {
        return (double) limit;
    }

    public DistributionAgreement copy() {
        return new DistributionAgreement(code, label, entityCode, reviewer, archived, limit, summary, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
