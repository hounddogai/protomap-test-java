package com.acme.finance.closeops.periodclose.slot;

import com.acme.finance.kit.text.Text;

/** The record of a adaptive period close estimate and its current status. */
public final class AdaptivePeriodCloseEstimate {
    private String code;
    private final String label;
    private int windowDays;
    private final int quantity;
    private final String currency;
    private int startsAt;
    private final double principal;
    private final boolean visible;
    private String invoiceRef;
    private final String fiscalPeriod;
    private AdaptivePeriodCloseEstimateStatus status;

    public AdaptivePeriodCloseEstimate(
            String code,
            String label,
            int windowDays,
            int quantity,
            String currency,
            int startsAt,
            double principal,
            boolean visible,
            String invoiceRef,
            String fiscalPeriod,
            AdaptivePeriodCloseEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.quantity = quantity;
        this.currency = currency;
        this.startsAt = startsAt;
        this.principal = principal;
        this.visible = visible;
        this.invoiceRef = invoiceRef;
        this.fiscalPeriod = fiscalPeriod;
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

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getCurrency() {
        return currency;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getPrincipal() {
        return principal;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public AdaptivePeriodCloseEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptivePeriodCloseEstimateStatus status) {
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

    public boolean canMoveTo(AdaptivePeriodCloseEstimateStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == AdaptivePeriodCloseEstimateStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == AdaptivePeriodCloseEstimateStatus.WITHDRAWN;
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

    public void moveTo(AdaptivePeriodCloseEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive period close estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "adaptive period close estimate", code);
    }

    public double effectiveExposure() {
        return Math.round((principal - (double) startsAt) * 100.0) / 100.0;
    }

    public AdaptivePeriodCloseEstimate copy() {
        return new AdaptivePeriodCloseEstimate(
                code,
                label,
                windowDays,
                quantity,
                currency,
                startsAt,
                principal,
                visible,
                invoiceRef,
                fiscalPeriod,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
