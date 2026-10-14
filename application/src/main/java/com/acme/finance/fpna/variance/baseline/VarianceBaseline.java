package com.acme.finance.fpna.variance.baseline;

import com.acme.finance.kit.text.Text;

/** A variance baseline. Its code is unique within a tenant. */
public final class VarianceBaseline {
    private String code;
    private String label;
    private double ratio;
    private final boolean archived;
    private double exposure;
    private final int valueDate;
    private VarianceBaselineStatus status;

    public VarianceBaseline(
            String code,
            String label,
            double ratio,
            boolean archived,
            double exposure,
            int valueDate,
            VarianceBaselineStatus status) {
        this.code = code;
        this.label = label;
        this.ratio = ratio;
        this.archived = archived;
        this.exposure = exposure;
        this.valueDate = valueDate;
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

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public int getValueDate() {
        return valueDate;
    }

    public VarianceBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(VarianceBaselineStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == VarianceBaselineStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == VarianceBaselineStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(VarianceBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "variance baseline", code);
    }

    public double effectiveValue() {
        return Math.round(ratio * exposure * 100.0) / 100.0;
    }

    public VarianceBaseline copy() {
        return new VarianceBaseline(code, label, ratio, archived, exposure, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
