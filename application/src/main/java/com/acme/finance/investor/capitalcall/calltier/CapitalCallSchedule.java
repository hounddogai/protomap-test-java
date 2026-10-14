package com.acme.finance.investor.capitalcall.calltier;

import com.acme.finance.kit.text.Text;

/** The record of a capital call schedule and its current status. */
public final class CapitalCallSchedule {
    private final String code;
    private final String label;
    private final String summary;
    private final String unit;
    private final double approvalLimit;
    private final String fiscalPeriod;
    private final double minimum;
    private final double exposure;
    private final boolean visible;
    private int version;
    private final double score;
    private CapitalCallScheduleStatus status;

    public CapitalCallSchedule(
            String code,
            String label,
            String summary,
            String unit,
            double approvalLimit,
            String fiscalPeriod,
            double minimum,
            double exposure,
            boolean visible,
            int version,
            double score,
            CapitalCallScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.summary = summary;
        this.unit = unit;
        this.approvalLimit = approvalLimit;
        this.fiscalPeriod = fiscalPeriod;
        this.minimum = minimum;
        this.exposure = exposure;
        this.visible = visible;
        this.version = version;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSummary() {
        return summary;
    }

    public String getUnit() {
        return unit;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getExposure() {
        return exposure;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getScore() {
        return score;
    }

    public CapitalCallScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallScheduleStatus status) {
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

    public boolean canMoveTo(CapitalCallScheduleStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == CapitalCallScheduleStatus.CLOSED;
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
                return next == CapitalCallScheduleStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netVolume() {
        return Math.round((exposure - score) * 100.0) / 100.0;
    }

    public CapitalCallSchedule copy() {
        return new CapitalCallSchedule(
                code,
                label,
                summary,
                unit,
                approvalLimit,
                fiscalPeriod,
                minimum,
                exposure,
                visible,
                version,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
