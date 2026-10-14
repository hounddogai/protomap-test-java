package com.acme.finance.fpna.variance.template;

import com.acme.finance.kit.text.Text;

/** One capped variance template, with what the planners need to act on it. */
public final class CappedVarianceTemplate {
    private final String code;
    private final String label;
    private int expiresAt;
    private final double weight;
    private final double taxRate;
    private final String segment;
    private CappedVarianceTemplateStatus status;

    public CappedVarianceTemplate(
            String code,
            String label,
            int expiresAt,
            double weight,
            double taxRate,
            String segment,
            CappedVarianceTemplateStatus status) {
        this.code = code;
        this.label = label;
        this.expiresAt = expiresAt;
        this.weight = weight;
        this.taxRate = taxRate;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getWeight() {
        return weight;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getSegment() {
        return segment;
    }

    public CappedVarianceTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(CappedVarianceTemplateStatus status) {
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

    public boolean canMoveTo(CappedVarianceTemplateStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == CappedVarianceTemplateStatus.PENDING || next == CappedVarianceTemplateStatus.CLOSED;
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
                return next == CappedVarianceTemplateStatus.SUSPENDED;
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

    public void moveTo(CappedVarianceTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped variance template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "capped variance template", code);
    }

    public double weightedExposure() {
        return Math.round(((double) expiresAt + weight) * 100.0) / 100.0;
    }

    public CappedVarianceTemplate copy() {
        return new CappedVarianceTemplate(code, label, expiresAt, weight, taxRate, segment, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
