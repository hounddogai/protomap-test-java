package com.acme.finance.fpna.variance.group;

import com.acme.finance.kit.text.Text;

/** A variance exception. Its code is unique within a tenant. */
public final class VarianceException {
    private final String code;
    private final String label;
    private final double exposure;
    private final String segment;
    private final double threshold;
    private final String fiscalPeriod;
    private final double principal;
    private final boolean pinned;
    private VarianceExceptionStatus status;

    public VarianceException(
            String code,
            String label,
            double exposure,
            String segment,
            double threshold,
            String fiscalPeriod,
            double principal,
            boolean pinned,
            VarianceExceptionStatus status) {
        this.code = code;
        this.label = label;
        this.exposure = exposure;
        this.segment = segment;
        this.threshold = threshold;
        this.fiscalPeriod = fiscalPeriod;
        this.principal = principal;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getExposure() {
        return exposure;
    }

    public String getSegment() {
        return segment;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getPrincipal() {
        return principal;
    }

    public boolean isPinned() {
        return pinned;
    }

    public VarianceExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceExceptionStatus status) {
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

    public boolean canMoveTo(VarianceExceptionStatus next) {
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
                return next == VarianceExceptionStatus.ACTIVE;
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

    public void moveTo(VarianceExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedValue() {
        return Math.round((exposure + threshold) * 100.0) / 100.0;
    }

    public VarianceException copy() {
        return new VarianceException(
                code,
                label,
                exposure,
                segment,
                threshold,
                fiscalPeriod,
                principal,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
