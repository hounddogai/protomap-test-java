package com.acme.finance.cashmgmt.forecast.agreement;

import com.acme.finance.kit.text.Text;

/** A adaptive forecast batch as the forecast team keeps it. */
public final class AdaptiveForecastBatch {
    private String code;
    private String name;
    private String label;
    private final double approvalLimit;
    private String fiscalPeriod;
    private final double rate;
    private final int tenorDays;
    private final String ledgerCode;
    private final int capacity;
    private int endsAt;
    private AdaptiveForecastBatchStatus status;

    public AdaptiveForecastBatch(
            String code,
            String name,
            String label,
            double approvalLimit,
            String fiscalPeriod,
            double rate,
            int tenorDays,
            String ledgerCode,
            int capacity,
            int endsAt,
            AdaptiveForecastBatchStatus status) {
        this.code = code;
        this.name = name;
        this.label = label;
        this.approvalLimit = approvalLimit;
        this.fiscalPeriod = fiscalPeriod;
        this.rate = rate;
        this.tenorDays = tenorDays;
        this.ledgerCode = ledgerCode;
        this.capacity = capacity;
        this.endsAt = endsAt;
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

    public void setName(String name) {
        this.name = name;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public double getRate() {
        return rate;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public AdaptiveForecastBatchStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveForecastBatchStatus status) {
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

    public boolean canMoveTo(AdaptiveForecastBatchStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == AdaptiveForecastBatchStatus.REJECTED || next == AdaptiveForecastBatchStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(AdaptiveForecastBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive forecast batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveValue() {
        return Math.round((approvalLimit + rate) * 100.0) / 100.0;
    }

    public AdaptiveForecastBatch copy() {
        return new AdaptiveForecastBatch(
                code,
                name,
                label,
                approvalLimit,
                fiscalPeriod,
                rate,
                tenorDays,
                ledgerCode,
                capacity,
                endsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
