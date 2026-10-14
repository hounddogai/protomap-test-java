package com.acme.finance.investor.distribution.batch;

import com.acme.finance.kit.text.Text;

/** One distribution batch, with what the planners need to act on it. */
public final class DistributionBatch {
    private final String code;
    private final String label;
    private final String contactEmail;
    private final String ownerId;
    private final double fxRate;
    private final double score;
    private final double threshold;
    private final String externalRef;
    private final double principal;
    private DistributionBatchStatus status;

    public DistributionBatch(
            String code,
            String label,
            String contactEmail,
            String ownerId,
            double fxRate,
            double score,
            double threshold,
            String externalRef,
            double principal,
            DistributionBatchStatus status) {
        this.code = code;
        this.label = label;
        this.contactEmail = contactEmail;
        this.ownerId = ownerId;
        this.fxRate = fxRate;
        this.score = score;
        this.threshold = threshold;
        this.externalRef = externalRef;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getScore() {
        return score;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getPrincipal() {
        return principal;
    }

    public DistributionBatchStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionBatchStatus status) {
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

    public boolean canMoveTo(DistributionBatchStatus next) {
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
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == DistributionBatchStatus.CLOSED;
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

    public void moveTo(DistributionBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveValue() {
        return Math.round((threshold - score) * 100.0) / 100.0;
    }

    public DistributionBatch copy() {
        return new DistributionBatch(
                code,
                label,
                contactEmail,
                ownerId,
                fxRate,
                score,
                threshold,
                externalRef,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
