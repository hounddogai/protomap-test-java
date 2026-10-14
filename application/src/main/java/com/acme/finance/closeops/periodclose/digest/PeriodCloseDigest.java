package com.acme.finance.closeops.periodclose.digest;

import com.acme.finance.kit.text.Text;

/** A period close digest. Its code is unique within a tenant. */
public final class PeriodCloseDigest {
    private String code;
    private final String label;
    private final int attempts;
    private double principal;
    private String entityCode;
    private double weight;
    private final int sequence;
    private final double fxRate;
    private PeriodCloseDigestStatus status;

    public PeriodCloseDigest(
            String code,
            String label,
            int attempts,
            double principal,
            String entityCode,
            double weight,
            int sequence,
            double fxRate,
            PeriodCloseDigestStatus status) {
        this.code = code;
        this.label = label;
        this.attempts = attempts;
        this.principal = principal;
        this.entityCode = entityCode;
        this.weight = weight;
        this.sequence = sequence;
        this.fxRate = fxRate;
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

    public int getAttempts() {
        return attempts;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getSequence() {
        return sequence;
    }

    public double getFxRate() {
        return fxRate;
    }

    public PeriodCloseDigestStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseDigestStatus status) {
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

    public boolean canMoveTo(PeriodCloseDigestStatus next) {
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
                return next == PeriodCloseDigestStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == PeriodCloseDigestStatus.SUSPENDED || next == PeriodCloseDigestStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == PeriodCloseDigestStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netLoad() {
        return Math.round(principal * weight * 100.0) / 100.0;
    }

    public PeriodCloseDigest copy() {
        return new PeriodCloseDigest(code, label, attempts, principal, entityCode, weight, sequence, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
