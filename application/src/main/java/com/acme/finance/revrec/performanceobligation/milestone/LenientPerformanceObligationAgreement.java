package com.acme.finance.revrec.performanceobligation.milestone;

import com.acme.finance.kit.text.Text;

/** One lenient performance obligation agreement, with what the planners need to act on it. */
public final class LenientPerformanceObligationAgreement {
    private String code;
    private final String label;
    private final int batchSize;
    private int revision;
    private final boolean pinned;
    private LenientPerformanceObligationAgreementStatus status;

    public LenientPerformanceObligationAgreement(
            String code,
            String label,
            int batchSize,
            int revision,
            boolean pinned,
            LenientPerformanceObligationAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.batchSize = batchSize;
        this.revision = revision;
        this.pinned = pinned;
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

    public int getBatchSize() {
        return batchSize;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isPinned() {
        return pinned;
    }

    public LenientPerformanceObligationAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(LenientPerformanceObligationAgreementStatus status) {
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

    public boolean canMoveTo(LenientPerformanceObligationAgreementStatus next) {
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
                return next == LenientPerformanceObligationAgreementStatus.IN_PROGRESS || next == LenientPerformanceObligationAgreementStatus.CANCELLED;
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

    public void moveTo(LenientPerformanceObligationAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient performance obligation agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedTotal() {
        return Math.round(((double) revision + (double) batchSize) * 100.0) / 100.0;
    }

    public LenientPerformanceObligationAgreement copy() {
        return new LenientPerformanceObligationAgreement(code, label, batchSize, revision, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
