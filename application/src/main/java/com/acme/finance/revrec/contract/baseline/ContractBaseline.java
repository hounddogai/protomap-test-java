package com.acme.finance.revrec.contract.baseline;

import com.acme.finance.kit.text.Text;

/** A contract baseline. Its code is unique within a tenant. */
public final class ContractBaseline {
    private String code;
    private String title;
    private String summary;
    private final int windowDays;
    private final int batchSize;
    private int endsAt;
    private double exposure;
    private final String fiscalPeriod;
    private final String currency;
    private ContractBaselineStatus status;

    public ContractBaseline(
            String code,
            String title,
            String summary,
            int windowDays,
            int batchSize,
            int endsAt,
            double exposure,
            String fiscalPeriod,
            String currency,
            ContractBaselineStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.windowDays = windowDays;
        this.batchSize = batchSize;
        this.endsAt = endsAt;
        this.exposure = exposure;
        this.fiscalPeriod = fiscalPeriod;
        this.currency = currency;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getCurrency() {
        return currency;
    }

    public ContractBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(ContractBaselineStatus status) {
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

    public boolean canMoveTo(ContractBaselineStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ContractBaselineStatus.VALIDATED || next == ContractBaselineStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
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

    public void moveTo(ContractBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netVolume() {
        return Math.round((double) endsAt * (double) windowDays * 100.0) / 100.0;
    }

    public ContractBaseline copy() {
        return new ContractBaseline(
                code,
                title,
                summary,
                windowDays,
                batchSize,
                endsAt,
                exposure,
                fiscalPeriod,
                currency,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
