package com.acme.finance.leasing.amortization.notice;

import com.acme.finance.kit.text.Text;

/** The record of a lenient amortization ledger and its current status. */
public final class LenientAmortizationLedger {
    private final String code;
    private final String label;
    private String timezone;
    private final int batchSize;
    private final double exposure;
    private final String externalRef;
    private final String summary;
    private final double margin;
    private final int durationMinutes;
    private final String description;
    private final int retries;
    private LenientAmortizationLedgerStatus status;

    public LenientAmortizationLedger(
            String code,
            String label,
            String timezone,
            int batchSize,
            double exposure,
            String externalRef,
            String summary,
            double margin,
            int durationMinutes,
            String description,
            int retries,
            LenientAmortizationLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.batchSize = batchSize;
        this.exposure = exposure;
        this.externalRef = externalRef;
        this.summary = summary;
        this.margin = margin;
        this.durationMinutes = durationMinutes;
        this.description = description;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getExposure() {
        return exposure;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getSummary() {
        return summary;
    }

    public double getMargin() {
        return margin;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getDescription() {
        return description;
    }

    public int getRetries() {
        return retries;
    }

    public LenientAmortizationLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(LenientAmortizationLedgerStatus status) {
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

    public boolean canMoveTo(LenientAmortizationLedgerStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == LenientAmortizationLedgerStatus.DONE || next == LenientAmortizationLedgerStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == LenientAmortizationLedgerStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(LenientAmortizationLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient amortization ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveValue() {
        return Math.round(((double) durationMinutes - exposure) * 100.0) / 100.0;
    }

    public LenientAmortizationLedger copy() {
        return new LenientAmortizationLedger(
                code,
                label,
                timezone,
                batchSize,
                exposure,
                externalRef,
                summary,
                margin,
                durationMinutes,
                description,
                retries,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
