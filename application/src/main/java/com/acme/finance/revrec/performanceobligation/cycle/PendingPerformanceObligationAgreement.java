package com.acme.finance.revrec.performanceobligation.cycle;

import com.acme.finance.kit.text.Text;

/** A pending performance obligation agreement. Its code is unique within a tenant. */
public final class PendingPerformanceObligationAgreement {
    private final String code;
    private final String label;
    private final double ratio;
    private final double exposure;
    private final String source;
    private final String externalRef;
    private final double maximum;
    private final String costCenter;
    private final boolean archived;
    private final int windowDays;
    private PendingPerformanceObligationAgreementStatus status;

    public PendingPerformanceObligationAgreement(
            String code,
            String label,
            double ratio,
            double exposure,
            String source,
            String externalRef,
            double maximum,
            String costCenter,
            boolean archived,
            int windowDays,
            PendingPerformanceObligationAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.ratio = ratio;
        this.exposure = exposure;
        this.source = source;
        this.externalRef = externalRef;
        this.maximum = maximum;
        this.costCenter = costCenter;
        this.archived = archived;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getRatio() {
        return ratio;
    }

    public double getExposure() {
        return exposure;
    }

    public String getSource() {
        return source;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public PendingPerformanceObligationAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(PendingPerformanceObligationAgreementStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingPerformanceObligationAgreementStatus next) {
        switch (status) {
            case NEW -> {
                return next == PendingPerformanceObligationAgreementStatus.QUEUED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == PendingPerformanceObligationAgreementStatus.DONE;
            }
            case DONE -> {
                return next == PendingPerformanceObligationAgreementStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PendingPerformanceObligationAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending performance obligation agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedValue() {
        return Math.round((ratio + exposure) * 100.0) / 100.0;
    }

    public PendingPerformanceObligationAgreement copy() {
        return new PendingPerformanceObligationAgreement(
                code,
                label,
                ratio,
                exposure,
                source,
                externalRef,
                maximum,
                costCenter,
                archived,
                windowDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
