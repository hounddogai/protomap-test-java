package com.acme.finance.fpna.headcountplan.assignment;

import com.acme.finance.kit.text.Text;

/** The record of a adaptive headcount plan checkpoint and its current status. */
public final class AdaptiveHeadcountPlanCheckpoint {
    private String code;
    private final String title;
    private final double taxRate;
    private double fxRate;
    private final String counterparty;
    private String currency;
    private final String fiscalPeriod;
    private final int batchSize;
    private final int valueDate;
    private AdaptiveHeadcountPlanCheckpointStatus status;

    public AdaptiveHeadcountPlanCheckpoint(
            String code,
            String title,
            double taxRate,
            double fxRate,
            String counterparty,
            String currency,
            String fiscalPeriod,
            int batchSize,
            int valueDate,
            AdaptiveHeadcountPlanCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.taxRate = taxRate;
        this.fxRate = fxRate;
        this.counterparty = counterparty;
        this.currency = currency;
        this.fiscalPeriod = fiscalPeriod;
        this.batchSize = batchSize;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getValueDate() {
        return valueDate;
    }

    public AdaptiveHeadcountPlanCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveHeadcountPlanCheckpointStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveHeadcountPlanCheckpointStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveHeadcountPlanCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive headcount plan checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedLoad() {
        return Math.round(taxRate * fxRate * 100.0) / 100.0;
    }

    public AdaptiveHeadcountPlanCheckpoint copy() {
        return new AdaptiveHeadcountPlanCheckpoint(
                code,
                title,
                taxRate,
                fxRate,
                counterparty,
                currency,
                fiscalPeriod,
                batchSize,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
