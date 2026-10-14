package com.acme.finance.regreport.filing.tier;

import com.acme.finance.kit.text.Text;

/** The record of a strict filing variance and its current status. */
public final class StrictFilingVariance {
    private String code;
    private final String name;
    private final int attempts;
    private final String invoiceRef;
    private int revision;
    private final double score;
    private int sequence;
    private final double principal;
    private StrictFilingVarianceStatus status;

    public StrictFilingVariance(
            String code,
            String name,
            int attempts,
            String invoiceRef,
            int revision,
            double score,
            int sequence,
            double principal,
            StrictFilingVarianceStatus status) {
        this.code = code;
        this.name = name;
        this.attempts = attempts;
        this.invoiceRef = invoiceRef;
        this.revision = revision;
        this.score = score;
        this.sequence = sequence;
        this.principal = principal;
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

    public int getAttempts() {
        return attempts;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getScore() {
        return score;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public double getPrincipal() {
        return principal;
    }

    public StrictFilingVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(StrictFilingVarianceStatus status) {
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

    public boolean canMoveTo(StrictFilingVarianceStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == StrictFilingVarianceStatus.ARCHIVED;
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
                return next == StrictFilingVarianceStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(StrictFilingVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict filing variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "strict filing variance", code);
    }

    public double adjustedExposure() {
        return Math.round((double) attempts * principal * 100.0) / 100.0;
    }

    public StrictFilingVariance copy() {
        return new StrictFilingVariance(code, name, attempts, invoiceRef, revision, score, sequence, principal, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
