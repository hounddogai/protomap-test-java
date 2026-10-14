package com.acme.finance.taxops.taxlot.batch;

import com.acme.finance.kit.text.Text;

/** One tax lot batch, with what the planners need to act on it. */
public final class TaxLotBatch {
    private String code;
    private final String name;
    private final double exposure;
    private String timezone;
    private double maximum;
    private String glAccount;
    private final String externalRef;
    private final String fiscalPeriod;
    private final double discount;
    private TaxLotBatchStatus status;

    public TaxLotBatch(
            String code,
            String name,
            double exposure,
            String timezone,
            double maximum,
            String glAccount,
            String externalRef,
            String fiscalPeriod,
            double discount,
            TaxLotBatchStatus status) {
        this.code = code;
        this.name = name;
        this.exposure = exposure;
        this.timezone = timezone;
        this.maximum = maximum;
        this.glAccount = glAccount;
        this.externalRef = externalRef;
        this.fiscalPeriod = fiscalPeriod;
        this.discount = discount;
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

    public double getExposure() {
        return exposure;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getDiscount() {
        return discount;
    }

    public TaxLotBatchStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotBatchStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxLotBatchStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TaxLotBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "tax lot batch", code);
    }

    public double netTotal() {
        return Math.round(maximum * exposure * 100.0) / 100.0;
    }

    public TaxLotBatch copy() {
        return new TaxLotBatch(
                code,
                name,
                exposure,
                timezone,
                maximum,
                glAccount,
                externalRef,
                fiscalPeriod,
                discount,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
