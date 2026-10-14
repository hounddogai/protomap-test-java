package com.acme.finance.cashmgmt.cashposition.positiondraft;

import com.acme.finance.kit.text.Text;

/** One cash position mapping, with what the planners need to act on it. */
public final class CashPositionMapping {
    private final String code;
    private final String title;
    private final double fxRate;
    private final int windowDays;
    private double principal;
    private String ownerId;
    private String invoiceRef;
    private final String country;
    private CashPositionMappingStatus status;

    public CashPositionMapping(
            String code,
            String title,
            double fxRate,
            int windowDays,
            double principal,
            String ownerId,
            String invoiceRef,
            String country,
            CashPositionMappingStatus status) {
        this.code = code;
        this.title = title;
        this.fxRate = fxRate;
        this.windowDays = windowDays;
        this.principal = principal;
        this.ownerId = ownerId;
        this.invoiceRef = invoiceRef;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getCountry() {
        return country;
    }

    public CashPositionMappingStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionMappingStatus status) {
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

    public boolean canMoveTo(CashPositionMappingStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == CashPositionMappingStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(CashPositionMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedLoad() {
        return Math.round((principal - (double) windowDays) * 100.0) / 100.0;
    }

    public CashPositionMapping copy() {
        return new CashPositionMapping(
                code,
                title,
                fxRate,
                windowDays,
                principal,
                ownerId,
                invoiceRef,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
