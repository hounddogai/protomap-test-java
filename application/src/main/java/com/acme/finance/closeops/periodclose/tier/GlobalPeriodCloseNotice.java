package com.acme.finance.closeops.periodclose.tier;

import com.acme.finance.kit.text.Text;

/** A global period close notice as the period close team keeps it. */
public final class GlobalPeriodCloseNotice {
    private String code;
    private final String title;
    private final int limit;
    private double margin;
    private final String invoiceRef;
    private final int graceDays;
    private final double fxRate;
    private final int retries;
    private String counterparty;
    private final double principal;
    private final double rate;
    private GlobalPeriodCloseNoticeStatus status;

    public GlobalPeriodCloseNotice(
            String code,
            String title,
            int limit,
            double margin,
            String invoiceRef,
            int graceDays,
            double fxRate,
            int retries,
            String counterparty,
            double principal,
            double rate,
            GlobalPeriodCloseNoticeStatus status) {
        this.code = code;
        this.title = title;
        this.limit = limit;
        this.margin = margin;
        this.invoiceRef = invoiceRef;
        this.graceDays = graceDays;
        this.fxRate = fxRate;
        this.retries = retries;
        this.counterparty = counterparty;
        this.principal = principal;
        this.rate = rate;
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

    public int getLimit() {
        return limit;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getRetries() {
        return retries;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getRate() {
        return rate;
    }

    public GlobalPeriodCloseNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalPeriodCloseNoticeStatus status) {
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

    public boolean canMoveTo(GlobalPeriodCloseNoticeStatus next) {
        switch (status) {
            case CREATED -> {
                return next == GlobalPeriodCloseNoticeStatus.VALIDATED || next == GlobalPeriodCloseNoticeStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == GlobalPeriodCloseNoticeStatus.PUBLISHED || next == GlobalPeriodCloseNoticeStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == GlobalPeriodCloseNoticeStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(GlobalPeriodCloseNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global period close notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double netValue() {
        return Math.round((margin - principal) * 100.0) / 100.0;
    }

    public GlobalPeriodCloseNotice copy() {
        return new GlobalPeriodCloseNotice(
                code,
                title,
                limit,
                margin,
                invoiceRef,
                graceDays,
                fxRate,
                retries,
                counterparty,
                principal,
                rate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
