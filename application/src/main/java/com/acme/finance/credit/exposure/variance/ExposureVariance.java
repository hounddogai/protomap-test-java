package com.acme.finance.credit.exposure.variance;

import com.acme.finance.kit.text.Text;

/** A exposure variance as the exposure team keeps it. */
public final class ExposureVariance {
    private final String code;
    private final String label;
    private final String invoiceRef;
    private double ratio;
    private final String summary;
    private final int valueDate;
    private final String fiscalPeriod;
    private int durationMinutes;
    private ExposureVarianceStatus status;

    public ExposureVariance(
            String code,
            String label,
            String invoiceRef,
            double ratio,
            String summary,
            int valueDate,
            String fiscalPeriod,
            int durationMinutes,
            ExposureVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.invoiceRef = invoiceRef;
        this.ratio = ratio;
        this.summary = summary;
        this.valueDate = valueDate;
        this.fiscalPeriod = fiscalPeriod;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public String getSummary() {
        return summary;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public ExposureVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureVarianceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ExposureVarianceStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ExposureVarianceStatus.APPROVED;
            }
            case APPROVED -> {
                return next == ExposureVarianceStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ExposureVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "exposure variance", code);
    }

    public double adjustedExposure() {
        return Math.round((ratio + (double) durationMinutes) * 100.0) / 100.0;
    }

    public ExposureVariance copy() {
        return new ExposureVariance(
                code,
                label,
                invoiceRef,
                ratio,
                summary,
                valueDate,
                fiscalPeriod,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
