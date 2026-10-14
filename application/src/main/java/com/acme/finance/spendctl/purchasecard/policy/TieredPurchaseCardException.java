package com.acme.finance.spendctl.purchasecard.policy;

import com.acme.finance.kit.text.Text;

/** A tiered purchase card exception. Its code is unique within a tenant. */
public final class TieredPurchaseCardException {
    private final String code;
    private final String label;
    private final double taxRate;
    private final double minimum;
    private final double weight;
    private final int windowDays;
    private final double exposure;
    private final double maximum;
    private final String checksum;
    private final String fiscalPeriod;
    private final int valueDate;
    private TieredPurchaseCardExceptionStatus status;

    public TieredPurchaseCardException(
            String code,
            String label,
            double taxRate,
            double minimum,
            double weight,
            int windowDays,
            double exposure,
            double maximum,
            String checksum,
            String fiscalPeriod,
            int valueDate,
            TieredPurchaseCardExceptionStatus status) {
        this.code = code;
        this.label = label;
        this.taxRate = taxRate;
        this.minimum = minimum;
        this.weight = weight;
        this.windowDays = windowDays;
        this.exposure = exposure;
        this.maximum = maximum;
        this.checksum = checksum;
        this.fiscalPeriod = fiscalPeriod;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getWeight() {
        return weight;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getExposure() {
        return exposure;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getValueDate() {
        return valueDate;
    }

    public TieredPurchaseCardExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(TieredPurchaseCardExceptionStatus status) {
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

    public boolean canMoveTo(TieredPurchaseCardExceptionStatus next) {
        switch (status) {
            case NEW -> {
                return next == TieredPurchaseCardExceptionStatus.QUEUED || next == TieredPurchaseCardExceptionStatus.RUNNING;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == TieredPurchaseCardExceptionStatus.DONE;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredPurchaseCardExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered purchase card exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedVolume() {
        return Math.round(((double) windowDays + minimum) * 100.0) / 100.0;
    }

    public TieredPurchaseCardException copy() {
        return new TieredPurchaseCardException(
                code,
                label,
                taxRate,
                minimum,
                weight,
                windowDays,
                exposure,
                maximum,
                checksum,
                fiscalPeriod,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
